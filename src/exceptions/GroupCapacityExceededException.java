package exceptions;

public class GroupCapacityExceededException extends Exception {
    public GroupCapacityExceededException(String message) {
        super(message);
    }
}