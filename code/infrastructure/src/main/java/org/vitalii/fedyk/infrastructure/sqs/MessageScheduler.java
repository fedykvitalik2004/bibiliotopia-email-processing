package org.vitalii.fedyk.infrastructure.sqs;

import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.vitalii.fedyk.domain.sqs.usecase.MessageProcessorUseCase;

/** Infrastructure scheduler responsible for triggering message processing at a fixed interval. */
@Component
@AllArgsConstructor
public class MessageScheduler {
  private final MessageProcessorUseCase messageProcessorUseCase;

  @Scheduled(fixedRate = 5000)
  public void process() {
    this.messageProcessorUseCase.execute();
  }
}
