package com.gulveryazilim.short_url.Exception;

import com.gulveryazilim.short_url.Exception.dto.ErrorDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handle600(Exception e) {
        return "error";
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<?> handle500(MethodArgumentNotValidException ex) {
        String message = "Validation failed";
        if (ex.getBindingResult().hasErrors() &&
                !ex.getBindingResult().getAllErrors().isEmpty() &&
                ex.getBindingResult().getFieldErrors().get(0) != null &&
                ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage() != null) {
            message = ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        }
        return new ResponseEntity<>(
                new ErrorDTO(message, HttpStatus.BAD_REQUEST, HttpStatus.BAD_REQUEST.value(), "BAD_REQUEST"),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ShortUrlException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Object handleShortUrlException(ShortUrlException shortUrlException,
                                          org.springframework.web.context.request.WebRequest request) {

        if ("GET".equalsIgnoreCase(
                ((org.springframework.web.context.request.ServletWebRequest) request).getRequest().getMethod())) {
            return new org.springframework.web.servlet.ModelAndView("error");
        }
        return new ResponseEntity<>(
                new ErrorDTO(shortUrlException.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR,
                        HttpStatus.INTERNAL_SERVER_ERROR.value(), shortUrlException.getKey()),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
}