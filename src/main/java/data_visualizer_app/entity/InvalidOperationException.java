package data_visualizer_app.entity;

/**
 * Thrown when an operation cannot be applied to a data table. The message is intended to be shown
 * to the user.
 */
public class InvalidOperationException extends RuntimeException {
  /** Creates the exception with a message that is shown to the user. */
  public InvalidOperationException(String message) {
    super(message);
  }
}
