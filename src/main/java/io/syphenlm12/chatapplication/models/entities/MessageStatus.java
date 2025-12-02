package io.syphenlm12.chatapplication.models.entities;

import io.syphenlm12.chatapplication.models.enums.DeliveryStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MessageStatus {

  private String userId;
  private String messageId;
  private DeliveryStatus status;
  @Builder.Default
  private Long statusTimestamp = System.currentTimeMillis();
}
