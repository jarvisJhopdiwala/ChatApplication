package io.syphenlm12.chatapplication.models.entities;

import io.syphenlm12.chatapplication.models.enums.UserStatus;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

  private String userId;

  @Builder.Default
  private UserStatus status = UserStatus.OFFLINE;
  @Builder.Default
  private Long lastSeenTimeStamp = System.currentTimeMillis();

  @Builder.Default
  private Long createdAt = System.currentTimeMillis();

  @Builder.Default
  private List<String> chatRoomIdsInWhichParticipating = new ArrayList<>();
}
