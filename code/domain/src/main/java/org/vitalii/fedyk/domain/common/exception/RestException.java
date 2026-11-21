package org.vitalii.fedyk.domain.common.exception;

/**
 * Custom runtime exception for REST-related errors.
 *
 * <p>This exception can be thrown from controllers, services, or repositories when an HTTP request
 * or REST operation fails or encounters invalid data.
 */
public class RestException extends RuntimeException {

  /**
   * Constructs a new {@code RestException} with the specified detail message.
   *
   * @param message the detail message explaining the reason for the exception
   */
  public RestException(String message) {
    super(message); // Passes the message to RuntimeException constructor
  }
}
