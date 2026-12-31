package dev.lawrencejohn.footballmanagement.exceptions;

public class TeamNotFoundException extends InvalidTeamDataException {
    public TeamNotFoundException(String id) {
        super("Team not found with ID: " + id);
    }
}
