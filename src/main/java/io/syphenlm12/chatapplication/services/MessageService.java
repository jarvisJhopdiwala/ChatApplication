package io.syphenlm12.chatapplication.services;

import io.syphenlm12.chatapplication.models.entities.Message;
import io.syphenlm12.chatapplication.models.requests.SendMessageRequest;
import java.util.List;

public interface MessageService {

  Message sendMessage(SendMessageRequest request);

  List<Message> getMessages(String chatRoomId, Integer limit);

  void readMessage(String messageId, String userId);
}
