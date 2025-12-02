package io.syphenlm12.chatapplication.models.entities;

import io.syphenlm12.chatapplication.models.enums.ChatType;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChatRoom implements Serializable {

  private Long createdAt;
  private String chatRoomId;
  private ChatType chatType;
  private String inviteLink;
  private String adminUserId;
  private String chatRoomName;
  @Builder.Default
  private Set<String> participatedByUserIds = new HashSet<>();

  public void addParticipant(String userId) {
    participatedByUserIds.add(userId);
  }
}