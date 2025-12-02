package io.syphenlm12.chatapplication.services.impl;

import io.syphenlm12.chatapplication.models.requests.SendMessageRequest;
import io.syphenlm12.chatapplication.models.entities.Message;
import io.syphenlm12.chatapplication.models.entities.MessageStatus;
import io.syphenlm12.chatapplication.models.enums.DeliveryStatus;
import io.syphenlm12.chatapplication.repository.ChatRoomRepository;
import io.syphenlm12.chatapplication.repository.MessageRepository;
import io.syphenlm12.chatapplication.services.MessageService;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.val;

@AllArgsConstructor
public class MessageServiceImpl implements MessageService {

  private final MessageRepository messageRepository;
  private final ChatRoomRepository chatRoomRepository;

  @Override
  public Message sendMessage(SendMessageRequest request) {
    val chatRoom = chatRoomRepository.getChatRoom(request.getChatRoomId());
    val messageId = UUID.randomUUID().toString();
    val message = Message.builder()
        .messageId(UUID.randomUUID().toString())
        .chatRoomId(request.getChatRoomId())
        .content(request.getContent())
        .senderUserId(request.getSenderUserId())
        .sentAt(Instant.now().toEpochMilli())
        .build();

    // persist the message into the datastore
    messageRepository.addMessageByMessageId(messageId, message);
    messageRepository.addMessageToChatRoom(request.getChatRoomId(), message);

    // persist the message status for each user in the chat room
    val usersInChatRoom = chatRoom.getParticipatedByUserIds();
    for(val userId : usersInChatRoom) {
      MessageStatus messageStatus;
      if(userId.equals(request.getSenderUserId())) {
        messageStatus = MessageStatus.builder().messageId(messageId).status(DeliveryStatus.SENT).userId(userId).build();
      } else {
        messageStatus = MessageStatus.builder().messageId(messageId).status(DeliveryStatus.DELIVERED).userId(userId).build();
      }
      messageRepository.addMessageStatusToMessageId(messageId, messageStatus);
      messageRepository.updateMessageStatusForUser(messageStatus);
    }
    return message;
  }

  @Override
  public List<Message> getMessages(String chatRoomId, Integer limit) {
    val allMessages = messageRepository.getMessagesByChatRoomId(chatRoomId);
    val filtered = allMessages.stream()
        .sorted((m1, m2) -> Long.compare(m2.getSentAt(), m1.getSentAt()))
        .toList();
    int limitVal = (limit != null) ? limit : 50;
    int end = Math.min(limitVal, filtered.size());
    return filtered.subList(0, end);
  }

  @Override
  public void readMessage(String messageId, String userId) {
    val optStatus = messageRepository.getUserMessageStatus(userId, messageId);
    optStatus.setStatus(DeliveryStatus.READ);
    messageRepository.updateMessageStatusForUser(optStatus);
    val statusList = messageRepository.getMessageStatusesOfMessageId(messageId);
    for(int i = 0; i < statusList.size(); i++) {
      if(statusList.get(i).getUserId().equals(userId)) {
        statusList.set(i, optStatus);
        break;
      }
    }
    messageRepository.saveMessageStatusListToMessageId(messageId, statusList);
    }
}
