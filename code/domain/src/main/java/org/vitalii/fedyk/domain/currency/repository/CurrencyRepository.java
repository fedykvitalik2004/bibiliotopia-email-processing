package org.vitalii.fedyk.domain.currency.repository;

import org.vitalii.fedyk.domain.currency.model.CurrencyResponse;

/** Repository interface for fetching currency exchange rates. */
public interface CurrencyRepository {
  CurrencyResponse getCurrencyExchangeRate(String baseCurrency, String[] currencies);
}
