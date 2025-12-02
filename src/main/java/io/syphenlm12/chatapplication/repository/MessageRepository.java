package io.syphenlm12.chatapplication.repository;

import io.syphenlm12.chatapplication.models.entities.Message;
import io.syphenlm12.chatapplication.models.entities.MessageStatus;
import java.util.List;

public interface MessageRepository {

  void addMessageByMessageId(String messageId, Message message);

  void addMessageToChatRoom(String chatRoomId, Message message);

  void updateMessageStatusForUser(MessageStatus messageStatus);

  void addMessageStatusToMessageId(String messageId, MessageStatus messageStatus);

  void saveMessageStatusListToMessageId(String messageId, List<MessageStatus> messageStatusList);

  MessageStatus getUserMessageStatus(String userId, String messageId);

  List<MessageStatus> getMessageStatusesOfMessageId(String messageId);

  List<Message> getMessagesByChatRoomId(String chatRoomId);
}
