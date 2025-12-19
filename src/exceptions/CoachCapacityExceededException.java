package exceptions;

public class CoachCapacityExceededException extends Exception {
    public CoachCapacityExceededException(String message) {
        super(message);
    }
}