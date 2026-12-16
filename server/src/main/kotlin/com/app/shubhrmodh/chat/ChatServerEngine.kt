package com.app.shubhrmodh.chat

import com.app.shubhrmodh.core.ChatEvent
import com.app.shubhrmodh.core.ChatMessage
import com.app.shubhrmodh.core.ChatRoom
import com.app.shubhrmodh.core.MessageStatus
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.response.respond
import io.ktor.server.websocket.DefaultWebSocketServerSession
import io.ktor.server.websocket.webSocket
import io.ktor.websocket.Frame
import io.ktor.websocket.readText
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArrayList

object ChatServerEngine {
    val json = Json {
        prettyPrint = false
        ignoreUnknownKeys = true
    }

    private val userSessions = ConcurrentHashMap<String, DefaultWebSocketServerSession>()

    private val roomsMap = ConcurrentHashMap<String, ChatRoom>()
    private val roomMessages = ConcurrentHashMap<String, CopyOnWriteArrayList<ChatMessage>>()

    init {
        val generalRoom = ChatRoom(
            id = "room_general",
            name = "General Lounge",
            description = "Community chat for portfolio visitors & developers",
            avatarUrl = null,
            isGroup = true
        )
        val techRoom = ChatRoom(
            id = "room_tech",
            name = "Android & KMP Tech",
            description = "Discussions on Kotlin Multiplatform, Compose, and Architecture",
            avatarUrl = null,
            isGroup = true
        )
        val botRoom = ChatRoom(
            id = "room_bot",
            name = "Portfolio AI Assistant",
            description = "Instant Q&A with Shubhr's interactive AI assistant",
            avatarUrl = null,
            isGroup = false
        )

        roomsMap[generalRoom.id] = generalRoom
        roomsMap[techRoom.id] = techRoom
        roomsMap[botRoom.id] = botRoom

        roomMessages[generalRoom.id] = CopyOnWriteArrayList(
            listOf(
                ChatMessage(
                    id = "msg_welcome_1",
                    roomId = "room_general",
                    senderId = "system",
                    senderName = "System",
                    content = "Welcome to the real-time instant messaging workspace!",
                    timestamp = System.currentTimeMillis(),
                    status = MessageStatus.READ,
                    isSystemMessage = true
                )
            )
        )
        roomMessages[techRoom.id] = CopyOnWriteArrayList(
            listOf(
                ChatMessage(
                    id = "msg_welcome_2",
                    roomId = "room_tech",
                    senderId = "shubhr_modh",
                    senderName = "Shubhr Modh",
                    content = "Hey there! Feel free to ask about KMP, Compose Multiplatform, or Ktor backend architecture.",
                    timestamp = System.currentTimeMillis() - 600000,
                    status = MessageStatus.READ
                )
            )
        )
        roomMessages[botRoom.id] = CopyOnWriteArrayList(
            listOf(
                ChatMessage(
                    id = "msg_welcome_3",
                    roomId = "room_bot",
                    senderId = "assistant_bot",
                    senderName = "Portfolio Bot",
                    content = "Hello! I am Shubhr's AI portfolio assistant. Ask me anything about skills, projects, or experience!",
                    timestamp = System.currentTimeMillis(),
                    status = MessageStatus.READ
                )
            )
        )
    }

    fun getRooms(): List<ChatRoom> {
        return roomsMap.values.map { room ->
            val msgs = roomMessages[room.id]
            val last = msgs?.lastOrNull()
            room.copy(lastMessage = last)
        }
    }

    fun getMessages(roomId: String): List<ChatMessage> {
        return roomMessages[roomId] ?: emptyList()
    }

    suspend fun registerUser(userId: String, session: DefaultWebSocketServerSession) {
        userSessions[userId] = session
    }

    fun unregisterUser(userId: String) {
        userSessions.remove(userId)
    }

    suspend fun broadcastToAll(event: ChatEvent) {
        val serialized = json.encodeToString(event)
        val frame = Frame.Text(serialized)
        userSessions.values.forEach { session ->
            try {
                session.send(frame)
            } catch (_: Exception) {
            }
        }
    }

    suspend fun handleIncomingEvent(userId: String, event: ChatEvent, session: DefaultWebSocketServerSession) {
        when (event) {
            is ChatEvent.SendMessage -> {
                val msg = event.message.copy(
                    timestamp = System.currentTimeMillis(),
                    status = MessageStatus.SENT
                )

                val list = roomMessages.getOrPut(msg.roomId) { CopyOnWriteArrayList() }
                list.add(msg)

                broadcastToAll(ChatEvent.SendMessage(msg))

                if (msg.roomId == "room_bot") {
                    session.launch {
                        delay(1000)
                        val botReply = ChatMessage(
                            id = "bot_${System.currentTimeMillis()}",
                            roomId = "room_bot",
                            senderId = "assistant_bot",
                            senderName = "Portfolio Bot",
                            content = getBotResponse(msg.content),
                            timestamp = System.currentTimeMillis(),
                            status = MessageStatus.SENT
                        )
                        list.add(botReply)
                        broadcastToAll(ChatEvent.SendMessage(botReply))
                    }
                }
            }
            is ChatEvent.TypingIndicator -> {
                broadcastToAll(event)
            }
            is ChatEvent.StatusUpdate -> {
                val list = roomMessages[event.roomId]
                list?.let { msgs ->
                    val index = msgs.indexOfFirst { it.id == event.messageId }
                    if (index != -1) {
                        msgs[index] = msgs[index].copy(status = event.status)
                    }
                }
                broadcastToAll(event)
            }
            else -> {
                broadcastToAll(event)
            }
        }
    }

    private fun getBotResponse(input: String): String {
        val lower = input.lowercase()
        return when {
            "skill" in lower || "tech" in lower ->
                "Shubhr specializes in Kotlin Multiplatform, Jetpack Compose, Android Architecture, and Ktor server backends!"
            "project" in lower || "app" in lower ->
                "Shubhr has built high-performance Android apps, KMP portfolio ecosystems, and AI problem solver platforms."
            "experience" in lower || "work" in lower ->
                "Shubhr has extensive background in mobile software engineering, UI design, and full-stack Kotlin development."
            "contact" in lower || "hire" in lower ->
                "You can reach Shubhr via the Contact section in this app or via email/LinkedIn!"
            else ->
                "Thanks for your message: '$input'. I am online to answer any questions about Shubhr's software engineering background!"
        }
    }
}

fun Route.chatRoutes() {
    get("/api/chat/rooms") {
        call.respond(ChatServerEngine.getRooms())
    }

    get("/api/chat/history") {
        val roomId = call.request.queryParameters["roomId"] ?: "room_general"
        call.respond(ChatServerEngine.getMessages(roomId))
    }

    webSocket("/ws/chat/{userId}") {
        val userId = call.parameters["userId"] ?: "user_${System.currentTimeMillis()}"
        ChatServerEngine.registerUser(userId, this)

        try {
            ChatServerEngine.broadcastToAll(ChatEvent.UserStatusChange(userId = userId, isOnline = true))

            for (frame in incoming) {
                if (frame is Frame.Text) {
                    val text = frame.readText()
                    try {
                        val event = ChatServerEngine.json.decodeFromString<ChatEvent>(text)
                        ChatServerEngine.handleIncomingEvent(userId, event, this)
                    } catch (e: Exception) {
                        println("Error decoding ChatEvent: ${e.message}")
                    }
                }
            }
        } catch (e: Exception) {
            println("WebSocket error for $userId: ${e.message}")
        } finally {
            ChatServerEngine.unregisterUser(userId)
            ChatServerEngine.broadcastToAll(ChatEvent.UserStatusChange(userId = userId, isOnline = false))
        }
    }
}
