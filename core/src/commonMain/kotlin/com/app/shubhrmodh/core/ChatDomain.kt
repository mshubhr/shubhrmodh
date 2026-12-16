package com.app.shubhrmodh.core

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class MessageStatus {
    PENDING,
    SENT,
    DELIVERED,
    READ,
    FAILED
}

@Serializable
data class ChatUser(
    val id: String,
    val name: String,
    val avatarUrl: String? = null,
    val role: String = "User",
    val isOnline: Boolean = false,
    val lastSeenTimestamp: Long = 0L,
)

@Serializable
data class ChatMessage(
    val id: String,
    val roomId: String,
    val senderId: String,
    val senderName: String,
    val content: String,
    val timestamp: Long = 0L,
    val status: MessageStatus = MessageStatus.SENT,
    val isSystemMessage: Boolean = false
)

@Serializable
data class ChatRoom(
    val id: String,
    val name: String,
    val description: String = "",
    val avatarUrl: String? = null,
    val participants: List<ChatUser> = emptyList(),
    val lastMessage: ChatMessage? = null,
    val unreadCount: Int = 0,
    val isGroup: Boolean = false
)

@Serializable
sealed class ChatEvent {

    @Serializable
    @SerialName("join_room")
    data class JoinRoom(
        val roomId: String,
        val userId: String,
        val userName: String
    ) : ChatEvent()

    @Serializable
    @SerialName("leave_room")
    data class LeaveRoom(
        val roomId: String,
        val userId: String
    ) : ChatEvent()

    @Serializable
    @SerialName("send_message")
    data class SendMessage(
        val message: ChatMessage
    ) : ChatEvent()

    @Serializable
    @SerialName("status_update")
    data class StatusUpdate(
        val messageId: String,
        val roomId: String,
        val status: MessageStatus
    ) : ChatEvent()

    @Serializable
    @SerialName("typing_indicator")
    data class TypingIndicator(
        val roomId: String,
        val userId: String,
        val userName: String,
        val isTyping: Boolean
    ) : ChatEvent()

    @Serializable
    @SerialName("user_status")
    data class UserStatusChange(
        val userId: String,
        val isOnline: Boolean
    ) : ChatEvent()
}
