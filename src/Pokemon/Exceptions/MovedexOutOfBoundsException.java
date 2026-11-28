package Pokemon.Exceptions;

public class MovedexOutOfBoundsException extends RuntimeException {
    public MovedexOutOfBoundsException(int movedexNumber) {
        super(movedexNumber + " is not a valid movedex number, only numbers 0 - 114  are allowed");
    }
}
