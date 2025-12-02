package io.syphenlm12.chatapplication.repository.impl;

import io.syphenlm12.chatapplication.database.InMemoryDataStore;
import io.syphenlm12.chatapplication.models.entities.ChatRoom;
import io.syphenlm12.chatapplication.models.entities.UserChatRoom;
import io.syphenlm12.chatapplication.repository.ChatRoomRepository;
import lombok.AllArgsConstructor;
import lombok.val;

@AllArgsConstructor
public class ChatRoomRepositoryImpl implements ChatRoomRepository {

  private final InMemoryDataStore cacheStore;

  @Override
  public void saveChatRoom(ChatRoom chatRoom) {
    cacheStore.saveChatRoom(chatRoom);
  }

  @Override
  public ChatRoom getChatRoom(String chatRoomId) {
    return cacheStore.getChatRoomCache().get(chatRoomId).orElseThrow(() ->
        new IllegalArgumentException("Chat room not found with id: " + chatRoomId));
  }

  public void saveInviteLinkMapping(String inviteLink, String chatRoomId) {
    if (inviteLink == null) {
      System.out.println("Invite link is null, skipping saveInviteLinkMapping.");
      return;
    }
    cacheStore.saveInviteLinkMapping(inviteLink, chatRoomId);
  }

  @Override
  public void saveUserChatRoomMapping(String userChatRoomKey, UserChatRoom userChatRoom) {
    cacheStore.addUserChatRoomToList(userChatRoom.getUserId(), userChatRoom.getChatRoomId());
    cacheStore.saveUserChatRoomMapping(userChatRoomKey, userChatRoom);
  }

  @Override
  public void addParticipant(String chatRoomId, String userId) {
    val optionalChatRoom = cacheStore.getChatRoom(chatRoomId);
    if(optionalChatRoom.isEmpty()) {
      throw new IllegalArgumentException("Chat room not found with id: " + chatRoomId);
    } else {
      val chatRoom = optionalChatRoom.get();
      if (!chatRoom.getParticipatedByUserIds().contains(userId)) {
        chatRoom.getParticipatedByUserIds().add(userId);
        cacheStore.saveChatRoom(chatRoom);
      }
    }
  }

  @Override
  public void removeParticipant(String chatRoomId, String userId) {
    val optionalChatRoom = cacheStore.getChatRoom(chatRoomId);
    if (optionalChatRoom.isEmpty()) {
      throw new IllegalArgumentException("Chat room not found with id: " + chatRoomId);
    } else {
      val chatRoom = optionalChatRoom.get();
      if (chatRoom.getParticipatedByUserIds().contains(userId)) {
        chatRoom.getParticipatedByUserIds().remove(userId);
        cacheStore.saveChatRoom(chatRoom);
      }
    }
  }
}
