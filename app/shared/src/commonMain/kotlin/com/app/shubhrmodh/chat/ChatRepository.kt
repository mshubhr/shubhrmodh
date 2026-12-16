package com.app.shubhrmodh.chat

import com.app.shubhrmodh.core.ChatEvent
import com.app.shubhrmodh.core.ChatMessage
import com.app.shubhrmodh.core.ChatRoom
import com.app.shubhrmodh.core.ChatUser
import com.app.shubhrmodh.core.MessageStatus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class ConnectionStatus {
    DISCONNECTED,
    CONNECTING,
    CONNECTED
}

class ChatRepository private constructor() {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val _connectionStatus = MutableStateFlow(ConnectionStatus.DISCONNECTED)
    val connectionStatus: StateFlow<ConnectionStatus> = _connectionStatus.asStateFlow()

    private val _currentUser = MutableStateFlow(
        ChatUser(
            id = "guest_user",
            name = "Guest User",
            avatarUrl = null,
            role = "Visitor",
            isOnline = true
        )
    )
    val currentUser: StateFlow<ChatUser> = _currentUser.asStateFlow()

    private val _rooms = MutableStateFlow<List<ChatRoom>>(emptyList())
    val rooms: StateFlow<List<ChatRoom>> = _rooms.asStateFlow()

    private val _selectedRoom = MutableStateFlow<ChatRoom?>(null)
    val selectedRoom: StateFlow<ChatRoom?> = _selectedRoom.asStateFlow()

    private val _messagesMap = MutableStateFlow<Map<String, List<ChatMessage>>>(emptyMap())
    val messagesMap: StateFlow<Map<String, List<ChatMessage>>> = _messagesMap.asStateFlow()

    private val _typingUsers = MutableStateFlow<Set<String>>(emptySet())
    val typingUsers: StateFlow<Set<String>> = _typingUsers.asStateFlow()

    init {
        loadDefaultRoomsAndMessages()
        connect("guest_user")
    }

    private fun loadDefaultRoomsAndMessages() {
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

        val initialRooms = listOf(generalRoom, techRoom, botRoom)
        _rooms.value = initialRooms
        _selectedRoom.value = generalRoom

        val initialMessages = mapOf(
            generalRoom.id to listOf(
                ChatMessage(
                    id = "msg_1",
                    roomId = generalRoom.id,
                    senderId = "system",
                    senderName = "System",
                    content = "Welcome to the real-time instant messaging workspace!",
                    timestamp = 1700000000000L,
                    status = MessageStatus.READ,
                    isSystemMessage = true
                ),
                ChatMessage(
                    id = "msg_2",
                    roomId = generalRoom.id,
                    senderId = "alex",
                    senderName = "Alex Rivera",
                    content = "Hi everyone! Checked out the new KMP architecture breakdown here.",
                    timestamp = 1700000060000L,
                    status = MessageStatus.READ
                )
            ),
            techRoom.id to listOf(
                ChatMessage(
                    id = "msg_3",
                    roomId = techRoom.id,
                    senderId = "shubhr_modh",
                    senderName = "Shubhr Modh",
                    content = "Welcome! Ask me anything about Compose Multiplatform, Ktor WebSockets, or clean architecture.",
                    timestamp = 1700000120000L,
                    status = MessageStatus.READ
                )
            ),
            botRoom.id to listOf(
                ChatMessage(
                    id = "msg_4",
                    roomId = botRoom.id,
                    senderId = "assistant_bot",
                    senderName = "Portfolio Bot",
                    content = "Hello! Ask me about Shubhr's skills, projects, or work history.",
                    timestamp = 1700000180000L,
                    status = MessageStatus.READ
                )
            )
        )
        _messagesMap.value = initialMessages

        updateRoomLastMessages()
    }

    fun connect(userId: String) {
        _connectionStatus.value = ConnectionStatus.CONNECTING
        scope.launch {
            delay(500)
            _connectionStatus.value = ConnectionStatus.CONNECTED
        }
    }

    fun selectRoom(room: ChatRoom) {
        _selectedRoom.value = room
        // Clear unread count for selected room
        val updatedRooms = _rooms.value.map {
            if (it.id == room.id) it.copy(unreadCount = 0) else it
        }
        _rooms.value = updatedRooms
    }

    fun sendMessage(content: String) {
        val room = _selectedRoom.value ?: return
        if (content.isBlank()) return

        val user = _currentUser.value
        val newMsg = ChatMessage(
            id = "msg_${getUniqueId()}",
            roomId = room.id,
            senderId = user.id,
            senderName = user.name,
            content = content.trim(),
            timestamp = getEpochMillis(),
            status = MessageStatus.SENT
        )

        addMessageToRoom(room.id, newMsg)

        if (room.id == "room_bot") {
            scope.launch {
                _typingUsers.value = _typingUsers.value + "Portfolio Bot"
                delay(1200)
                _typingUsers.value = _typingUsers.value - "Portfolio Bot"

                val botReply = ChatMessage(
                    id = "bot_${getUniqueId()}",
                    roomId = room.id,
                    senderId = "assistant_bot",
                    senderName = "Portfolio Bot",
                    content = generateBotReply(content),
                    timestamp = getEpochMillis(),
                    status = MessageStatus.SENT
                )
                addMessageToRoom(room.id, botReply)
            }
        }
    }

    fun sendTyping(isTyping: Boolean) {
        val room = _selectedRoom.value ?: return
        val user = _currentUser.value
        val event = ChatEvent.TypingIndicator(
            roomId = room.id,
            userId = user.id,
            userName = user.name,
            isTyping = isTyping
        )
    }

    private fun addMessageToRoom(roomId: String, message: ChatMessage) {
        val currentMap = _messagesMap.value.toMutableMap()
        val currentList = (currentMap[roomId] ?: emptyList()).toMutableList()
        currentList.add(message)
        currentMap[roomId] = currentList
        _messagesMap.value = currentMap

        updateRoomLastMessages()
    }

    private fun updateRoomLastMessages() {
        val msgs = _messagesMap.value
        val updatedRooms = _rooms.value.map { room ->
            val last = msgs[room.id]?.lastOrNull()
            room.copy(lastMessage = last)
        }
        _rooms.value = updatedRooms
    }

    private fun generateBotReply(query: String): String {
        val lower = query.lowercase()
        return when {
            "skill" in lower || "tech" in lower || "stack" in lower ->
                "Shubhr is proficient in Kotlin Multiplatform, Jetpack Compose, Android SDK, Ktor, Room, Coroutines, and MVVM/MVI architecture!"
            "project" in lower || "app" in lower ->
                "Shubhr has engineered real-time apps, developer toolkits, multi-target web dashboards, and AI solver tools!"
            "experience" in lower || "job" in lower ->
                "Shubhr has leading experience building scalable Android applications and performant cross-platform software systems."
            "contact" in lower || "email" in lower || "hire" in lower ->
                "Feel free to drop a message in the Contact screen or email Shubhr directly via the portfolio contact option!"
            else ->
                "Thanks for reaching out! I'm live in this workspace to answer questions regarding Shubhr's software projects and technical expertise."
        }
    }

    private var idCounter = 1000L
    private fun getUniqueId(): String {
        idCounter++
        return "$idCounter"
    }

    private fun getEpochMillis(): Long {
        return 1700000200000L + (idCounter * 1000)
    }

    companion object {
        val instance by lazy { ChatRepository() }
    }
}
