package io.syphenlm12.chatapplication.services;

import io.syphenlm12.chatapplication.models.requests.CreateChatRoomRequest;
import io.syphenlm12.chatapplication.models.entities.ChatRoom;

public interface ChatRoomService {

  ChatRoom createChatRoom(CreateChatRoomRequest request);

  void addParticipant(String chatRoomId, String userId);

  void removeParticipant(String chatRoomId, String userId);

  ChatRoom getChatRoom(String chatRoomId);
}
