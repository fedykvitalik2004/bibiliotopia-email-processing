package org.vitalii.fedyk.domain.currency.model;

import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class CurrencyResponse {
  private Map<String, String> meta;
  private Map<String, CurrencyValue> data;
}
