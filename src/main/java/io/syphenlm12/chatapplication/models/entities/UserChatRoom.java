package io.syphenlm12.chatapplication.models.entities;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserChatRoom {

  private String userId;
  private String chatRoomId;
  @Builder.Default
  private Integer unreadCount = 0;
  @Builder.Default
  private Long joinedAt = System.currentTimeMillis();

  public void incrementUnreadCount() {
    unreadCount++;
  }
}
