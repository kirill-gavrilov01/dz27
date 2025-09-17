import StorageService.NoSuchProductException;
import controller.ControllerAdvice;
import controller.ExceptionHandler;
import controller.HttpStatus;
import controller.ResponseEntity;

// Аннотация для перехвата исключений в контроллерах
@ControllerAdvice
public class ShopControllerAdvice {

    // Обработка исключения NoSuchProductException
    @ExceptionHandler(NoSuchProductException.class)
    public ResponseEntity<ShopError> handleNoSuchProductException(NoSuchProductException ex) {

        // Формируем объект ошибки
        ShopError error = new ShopError("PRODUCT_NOT_FOUND", ex.getMessage());

        // Возвращаем ошибку с HTTP-статусом 404 (Not Found)
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}

