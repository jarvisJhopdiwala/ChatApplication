package io.syphenlm12.chatapplication.services.impl;

import io.syphenlm12.chatapplication.models.requests.CreateChatRoomRequest;
import io.syphenlm12.chatapplication.models.entities.ChatRoom;
import io.syphenlm12.chatapplication.models.entities.UserChatRoom;
import io.syphenlm12.chatapplication.models.enums.ChatType;
import io.syphenlm12.chatapplication.repository.ChatRoomRepository;
import io.syphenlm12.chatapplication.services.ChatRoomService;
import java.time.Instant;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.val;

@AllArgsConstructor
public class ChatRoomServiceImpl implements ChatRoomService {

  private final ChatRoomRepository chatRoomRepository;

  @Override
  public ChatRoom createChatRoom(CreateChatRoomRequest request) {
    if (!validateCreationChatRoomRequest(request)) {
      throw new IllegalArgumentException("One-to-one chat room must have exactly two participants.");
    }
    val inviteLink = generateInviteLink(request.getChatType());
    val chatRoomId = UUID.randomUUID().toString();
    val chatRoom = ChatRoom.builder()
        .chatRoomId(chatRoomId)
        .chatType(request.getChatType())
        .inviteLink(inviteLink)
        .adminUserId(request.getAdminUserId())
        .createdAt(Instant.now().toEpochMilli())
        .build();
    request.getParticipantUserIds().forEach(uid -> {
      chatRoom.addParticipant(uid);
      chatRoomRepository.saveUserChatRoomMapping(uid + ":" + chatRoomId,
          UserChatRoom.builder().userId(uid).chatRoomId(chatRoomId).build());
    });
    chatRoomRepository.saveChatRoom(chatRoom);
    chatRoomRepository.saveInviteLinkMapping(inviteLink, chatRoomId);
    return chatRoom;
  }

  @Override
  public void addParticipant(String chatRoomId, String userId) {
    chatRoomRepository.addParticipant(chatRoomId, userId);
  }

  @Override
  public void removeParticipant(String chatRoomId, String userId) {
    chatRoomRepository.removeParticipant(chatRoomId, userId);
  }

  @Override
  public ChatRoom getChatRoom(String chatRoomId) {
    return chatRoomRepository.getChatRoom(chatRoomId);
  }

  private String generateInviteLink(ChatType chatType) {
    if (chatType.equals(ChatType.ONE_TO_ONE)) {
      return null;
    }
    return UUID.randomUUID().toString();
  }

  private boolean validateCreationChatRoomRequest(CreateChatRoomRequest request) {
    if (request == null || (request.getChatType() == ChatType.ONE_TO_ONE &&
        (request.getParticipantUserIds() == null || request.getParticipantUserIds().size() != 2))) {
      return false;
    }
    return request.getChatType() != ChatType.GROUP || (request.getChatRoomName() != null
        && !request.getChatRoomName().isEmpty());
  }
}
