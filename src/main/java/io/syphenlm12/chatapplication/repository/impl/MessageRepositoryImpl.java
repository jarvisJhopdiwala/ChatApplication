package io.syphenlm12.chatapplication.repository.impl;

import io.syphenlm12.chatapplication.database.InMemoryDataStore;
import io.syphenlm12.chatapplication.models.entities.Message;
import io.syphenlm12.chatapplication.models.entities.MessageStatus;
import io.syphenlm12.chatapplication.repository.MessageRepository;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.val;

@AllArgsConstructor
public class MessageRepositoryImpl implements MessageRepository {

  private final InMemoryDataStore dataStore;

  @Override
  public void addMessageByMessageId(String messageId, Message message) {
    dataStore.getMessageCache().put(messageId, message);
  }

  @Override
  public void addMessageToChatRoom(String chatRoomId, Message message) {
    dataStore.getChatRoomMessagesCache().getStore()
        .computeIfAbsent(chatRoomId, k -> new ArrayList<>())
        .add(message);
  }

  @Override
  public void updateMessageStatusForUser(MessageStatus messageStatus) {
    dataStore.getUserMessageStatus()
        .put(getUserMessageStatusKey(messageStatus.getUserId(), messageStatus.getMessageId()),
            messageStatus);
  }

  @Override
  public void addMessageStatusToMessageId(String messageId, MessageStatus messageStatus) {
    val statusList = dataStore.getMessageStatusCache().getStore()
        .computeIfAbsent(messageId, k -> new ArrayList<>());
    statusList.add(messageStatus);
  }

  @Override
  public void saveMessageStatusListToMessageId(String messageId,
      List<MessageStatus> messageStatusList) {
    dataStore.getMessageStatusCache().put(messageId, messageStatusList);
  }

  @Override
  public MessageStatus getUserMessageStatus(String userId, String messageId) {
    return dataStore.getUserMessageStatus().get(getUserMessageStatusKey(userId, messageId)).orElse(null);
  }

  @Override
  public List<MessageStatus> getMessageStatusesOfMessageId(String messageId) {
    return dataStore.getMessageStatusCache().get(messageId).orElse(new ArrayList<>());
  }

  @Override
  public List<Message> getMessagesByChatRoomId(String chatRoomId) {
    return dataStore.getChatRoomMessagesCache().get(chatRoomId).orElse(new ArrayList<>());
  }

  private String getUserMessageStatusKey(String userId, String messageId) {
    return userId + ":" + messageId;
  }
}
