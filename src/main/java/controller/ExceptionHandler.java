package controller;

import StorageService.NoSuchProductException;

public @interface ExceptionHandler {
    Class<NoSuchProductException> value();
}
