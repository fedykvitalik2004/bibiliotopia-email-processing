package org.vitalii.fedyk.infrastructure.currency.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import org.vitalii.fedyk.domain.common.exception.RestException;
import org.vitalii.fedyk.domain.currency.model.CurrencyResponse;
import org.vitalii.fedyk.domain.currency.repository.CurrencyRepository;
import org.vitalii.fedyk.infrastructure.utility.ParameterStringBuilder;

/** {@inheritDoc} */
@Repository
@Slf4j
public class CurrencyRepositoryImpl implements CurrencyRepository {
  @Value("${currency_api.url}")
  private String apiUrl;

  @Value("${currency_api.key}")
  private String key;

  private final ObjectMapper objectMapper;

  @Autowired
  public CurrencyRepositoryImpl(final ObjectMapper objectMapper) {
    this.objectMapper = objectMapper;
  }

  @Override
  public CurrencyResponse getCurrencyExchangeRate(
      final String baseCurrency, final String[] currencies) {
    try {
      final String formattedCurrencies = String.join(",", currencies);

      final String params =
          ParameterStringBuilder.getParamsString(
              Map.of(
                  "apikey", key, "base_currency", baseCurrency, "currencies", formattedCurrencies));

      final URL url = new URL(apiUrl + params);
      final HttpURLConnection connection = (HttpURLConnection) url.openConnection();
      connection.setRequestMethod("GET");

      // Used when status is < 400
      try (final InputStream is = connection.getInputStream()) {
        final byte[] body = is.readAllBytes();
        return objectMapper.readValue(body, CurrencyResponse.class);
      }
    } catch (Exception e) {
      log.error(
          "{}",
          e.getMessage()); // todo: should be removed if it is server error, because it contains
      // a key
      throw new RestException("Exception happened during retrieving currencies");
    }
  }
}
