package io.syphenlm12.chatapplication.models.requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SendMessageRequest {

  private String chatRoomId;
  private String senderUserId;
  private String content;
}
