package org.vitalii.fedyk.application.email.usecase;

import java.util.Locale;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.vitalii.fedyk.application.email.mapper.PurchaseEmailContextMapper;
import org.vitalii.fedyk.domain.common.LocaleResolver;
import org.vitalii.fedyk.domain.email.model.PurchaseEmailContext;
import org.vitalii.fedyk.domain.email.repository.EmailRepository;
import org.vitalii.fedyk.domain.email.usecase.EmailProcessingUseCase;
import org.vitalii.fedyk.domain.sqs.model.PurchaseCompleteEvent;

@Service
@AllArgsConstructor
public class EmailProcessingUseCaseImpl implements EmailProcessingUseCase {
  private final EmailRepository emailRepository;

  private final LocaleResolver localeResolver;

  private final PurchaseEmailContextMapper purchaseEmailContextMapper;

  @Override
  public void sendBookPurchaseEmail(final PurchaseCompleteEvent bookPurchaseData) {
    final Locale locale = this.localeResolver.resolveLocale(bookPurchaseData.getLocale());

    final PurchaseEmailContext purchaseData =
        this.purchaseEmailContextMapper.toEmailContext(bookPurchaseData);

    this.emailRepository.sendBooksPurchaseEmail(purchaseData, bookPurchaseData.getEmail(), locale);
  }
}
