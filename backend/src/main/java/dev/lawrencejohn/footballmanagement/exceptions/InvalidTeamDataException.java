package dev.lawrencejohn.footballmanagement.exceptions;

public class InvalidTeamDataException extends RuntimeException {
    public InvalidTeamDataException(String message) {
        super(message);
    }
}
