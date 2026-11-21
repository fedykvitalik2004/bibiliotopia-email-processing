package org.vitalii.fedyk.infrastructure.utility;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import lombok.experimental.UtilityClass;
import org.apache.commons.lang3.StringUtils;

/**
 * Utility class for building URL parameter strings.
 *
 * <p>Provides helper methods for safely encoding URL query parameters using UTF-8 encoding.
 */
@UtilityClass
public class ParameterStringBuilder {

  /**
   * Builds URL query parameter string from map of parameters.
   *
   * <p>The method:
   *
   * <ul>
   *   <li>Encodes parameter names using {@link URLEncoder}
   *   <li>Encodes parameter values using UTF-8 charset
   *   <li>Joins parameters using standard URL query format
   * </ul>
   *
   * <p>Example:
   *
   * <pre>
   * Input:
   *   { "userId" : "123", "name" : "John Doe" }
   *
   * Output:
   *   ?userId=123&name=John+Doe
   * </pre>
   *
   * @param params map of parameters to encode
   * @return encoded query string starting with '?' or empty string if map is empty
   * @throws NullPointerException if params is null
   */
  public static String getParamsString(final Map<String, ?> params) {

    if (params.isEmpty()) {
      return StringUtils.EMPTY;
    }

    final StringBuilder result = new StringBuilder("?");

    for (Map.Entry<String, ?> entry : params.entrySet()) {
      result.append(URLEncoder.encode(entry.getKey(), StandardCharsets.UTF_8));
      result.append("=");
      result.append(URLEncoder.encode(entry.getValue().toString(), StandardCharsets.UTF_8));
      result.append("&");
    }

    if (!result.isEmpty()) {
      result.setLength(result.length() - 1);
    }

    return result.toString();
  }
}
