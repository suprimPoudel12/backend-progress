// Extending Exception makes this a checked exception
public class InvalidSemException extends Exception {
    public InvalidSemException(String message) {
        super(message); // Passes the error message to the parent Exception class
    }
}
