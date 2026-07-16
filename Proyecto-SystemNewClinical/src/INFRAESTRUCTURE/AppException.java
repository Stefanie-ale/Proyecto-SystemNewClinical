package INFRAESTRUCTURE;

public class AppException extends RuntimeException {
    public AppException(String message,String details) {
        super(message);
    }

}
