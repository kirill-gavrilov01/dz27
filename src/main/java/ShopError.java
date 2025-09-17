public final class ShopError {

    private final String code;
    private final String message;

    // Конструктор с параметрами
    public ShopError(String code, String message) {
        this.code = code;
        this.message = message;
    }

    // Геттеры для полей
    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "ShopError{" +
                "code='" + code + '\\';

    }
}
