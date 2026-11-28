package Pokemon.Exceptions;

public class InsufficientTeamMembersException extends RuntimeException {
    public InsufficientTeamMembersException(String message) {
        super(message);
    }
}
