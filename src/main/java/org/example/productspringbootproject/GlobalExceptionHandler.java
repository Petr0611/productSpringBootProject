package org.example.productspringbootproject;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

//говорит Spring, что это обработчик ошибок для всех REST контроллеров
@RestControllerAdvice

public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException e) {
        return new ResponseEntity<>("Error " + e.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
        return new ResponseEntity<>("Error " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>>handleValidationException(MethodArgumentNotValidException e) {
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(error -> { // ex.getBindingResult().getFieldErrors() — достаём список ошибок в полях.

            errors.put(error.getField(), error.getDefaultMessage()); // error.getDefaultMessage() — получаем сообщение ошибки (например, "Название продукта не может быть пустым").

        });
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST); // Отправляем карту ошибок клиенту в JSON-формате.

    }

}

// @RestControllerAdvice — говорит Spring, что здесь глобальные обработчики ошибок для всех контроллеров.

//  handleRuntimeException — ловит все RuntimeException и возвращает код 400 Bad Request.

//   handleException — ловит вообще любые остальные Exception и возвращает код 500 Internal Server Error.

