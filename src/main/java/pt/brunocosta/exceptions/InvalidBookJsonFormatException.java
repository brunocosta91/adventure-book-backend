package pt.brunocosta.exceptions;

public class InvalidBookJsonFormatException extends RuntimeException {

  public InvalidBookJsonFormatException( String message, Throwable cause ) {
    super( message, cause );
  }
}
