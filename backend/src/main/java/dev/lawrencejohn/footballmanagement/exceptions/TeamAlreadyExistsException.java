package dev.lawrencejohn.footballmanagement.exceptions;

public class TeamAlreadyExistsException extends InvalidTeamDataException {
    public TeamAlreadyExistsException(String name) {
        super("Team already exists: " + name);
    }
}
