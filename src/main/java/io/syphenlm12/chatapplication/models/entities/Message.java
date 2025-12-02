package io.syphenlm12.chatapplication.models.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Message {

  private String messageId;
  private String chatRoomId;
  private String senderUserId;
  private String content;
  private Long sentAt;
}
