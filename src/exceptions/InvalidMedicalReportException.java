package exceptions;

public class InvalidMedicalReportException extends Exception {
    public InvalidMedicalReportException(String message) {
        super(message);
    }
}