package io.syphenlm12.chatapplication.models.requests;

import io.syphenlm12.chatapplication.models.enums.ChatType;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateChatRoomRequest {

  private ChatType chatType;
  private String adminUserId;
  private String chatRoomName;
  private Set<String> participantUserIds;
}
