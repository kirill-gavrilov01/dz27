import controller.ExceptionHandler;
import controller.HttpStatus;
import controller.ResponseEntity;

public class NoSuchProductException extends RuntimeException {
    public NoSuchProductException(String message) {
        super(message);
    }
}
