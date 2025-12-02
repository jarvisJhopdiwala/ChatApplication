package io.syphenlm12.chatapplication.repository;

import io.syphenlm12.chatapplication.models.entities.ChatRoom;
import io.syphenlm12.chatapplication.models.entities.UserChatRoom;

public interface ChatRoomRepository {

  void saveChatRoom(ChatRoom chatRoom);

  ChatRoom getChatRoom(String chatRoomId);

  void saveInviteLinkMapping(String inviteLink, String chatRoomId);

  void saveUserChatRoomMapping(String userChatRoomKey, UserChatRoom userChatRoom);

  void addParticipant(String chatRoomId, String userId);

  void removeParticipant(String chatRoomId, String userId);
}
