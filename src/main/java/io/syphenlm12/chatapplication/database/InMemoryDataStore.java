package io.syphenlm12.chatapplication.database;

import io.syphenlm12.chatapplication.models.entities.ChatRoom;
import io.syphenlm12.chatapplication.models.entities.Message;
import io.syphenlm12.chatapplication.models.entities.MessageStatus;
import io.syphenlm12.chatapplication.models.entities.User;
import io.syphenlm12.chatapplication.models.entities.UserChatRoom;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import lombok.Getter;

@Getter
public class InMemoryDataStore {

  private final CacheAccessCommands<String, User> userCache; // userId -> User
  private final CacheAccessCommands<String, ChatRoom> chatRoomCache; // chatRoomId -> ChatRoom
  private final CacheAccessCommands<String, Message> messageCache; // messageId -> Message
  private final CacheAccessCommands<String, List<Message>> chatRoomMessagesCache; // chatRoomId -> List<Message>
  private final CacheAccessCommands<String, String> inviteLinksCache; // inviteLink -> chatRoomId

  // Read receipts
  private final CacheAccessCommands<String, List<MessageStatus>> messageStatusCache; // messageId -> List<MessageStatus>
  private final CacheAccessCommands<String, MessageStatus> userMessageStatus; // userId:messageId -> MessageStatus


  // User Mappings
  private final CacheAccessCommands<String, UserChatRoom> userChatRoomCache; // userId:chatRoomId -> UserChatRoom
  private final CacheAccessCommands<String, List<String>> userChatRoomListCache; // userId -> List<chatRoomId>

  public InMemoryDataStore() {
    this.userCache = new CacheAccessCommands<>(new ConcurrentHashMap<>());
    this.chatRoomCache = new CacheAccessCommands<>(new ConcurrentHashMap<>());
    this.messageCache = new CacheAccessCommands<>(new ConcurrentHashMap<>());
    this.chatRoomMessagesCache = new CacheAccessCommands<>(new ConcurrentHashMap<>());

    this.messageStatusCache = new CacheAccessCommands<>(new ConcurrentHashMap<>());
    this.userMessageStatus = new CacheAccessCommands<>(new ConcurrentHashMap<>());

    this.userChatRoomCache = new CacheAccessCommands<>(new ConcurrentHashMap<>());
    this.userChatRoomListCache = new CacheAccessCommands<>(new ConcurrentHashMap<>());
    this.inviteLinksCache = new CacheAccessCommands<>(new ConcurrentHashMap<>());
  }

  public void clearAll() {
    chatRoomCache.clear();
    messageCache.clear();
    chatRoomMessagesCache.clear();
    userChatRoomCache.clear();
    userChatRoomListCache.clear();
    inviteLinksCache.clear();
  }

  public void saveChatRoom(ChatRoom chatRoom) {
    chatRoomCache.put(chatRoom.getChatRoomId(), chatRoom);
  }

  public Optional<ChatRoom> getChatRoom(String chatRoomId) {
    return chatRoomCache.get(chatRoomId);
  }

  public void saveInviteLinkMapping(String inviteLink, String chatRoomId) {
    inviteLinksCache.put(inviteLink, chatRoomId);
  }

  public void saveUserChatRoomMapping(String userChatRoomKey, UserChatRoom userChatRoom) {
    userChatRoomCache.put(userChatRoomKey, userChatRoom);
  }

  public void addUserChatRoomToList(String userId, String chatRoomId) {
    List<String> chatRoomIds = userChatRoomListCache.get(userId).orElseGet(() -> {
      List<String> newList = new java.util.ArrayList<>();
      userChatRoomListCache.put(userId, newList);
      return newList;
    });
    if (!chatRoomIds.contains(chatRoomId)) {
      chatRoomIds.add(chatRoomId);
    }
  }
}
