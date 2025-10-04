package com.prueba.tareasservice.exception;

import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    // 400 - JSON mal formado / tipos incorrectos
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiError> handleNotReadable(HttpMessageNotReadableException ex, HttpServletRequest req) {
        ApiError api = new ApiError(HttpStatus.BAD_REQUEST, "Cuerpo de la petición inválido o mal formado", req.getRequestURI());
        return ResponseEntity.badRequest().body(api);
    }

    // 400 - Validación @Valid en @RequestBody
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpServletRequest req) {
        List<String> details = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fe -> fe.getField() + ": " + (fe.getDefaultMessage() != null ? fe.getDefaultMessage() : "inválido"))
                .collect(Collectors.toList());
        ApiError api = new ApiError(HttpStatus.BAD_REQUEST, "Validación fallida", req.getRequestURI(), details);
        return ResponseEntity.badRequest().body(api);
    }

    // 400 - Validación en params/path (@Validated + @Min, etc.)
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiError> handleConstraintViolation(ConstraintViolationException ex, HttpServletRequest req) {
        List<String> details = ex.getConstraintViolations().stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.toList());
        ApiError api = new ApiError(HttpStatus.BAD_REQUEST, "Parámetros inválidos", req.getRequestURI(), details);
        return ResponseEntity.badRequest().body(api);
    }

    // 404 - Recurso no encontrado
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(NotFoundException ex, HttpServletRequest req) {
        ApiError api = new ApiError(HttpStatus.NOT_FOUND, ex.getMessage(), req.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(api);
    }

    // 409 - Violaciones de integridad (FK/UK, etc.)
    @ExceptionHandler({DataIntegrityViolationException.class})
    public ResponseEntity<ApiError> handleIntegrity(DataIntegrityViolationException ex, HttpServletRequest req) {
        ApiError api = new ApiError(HttpStatus.CONFLICT, "Violación de integridad de datos", req.getRequestURI());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(api);
    }

    // 422 - Regla de negocio
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiError> handleBusiness(BusinessException ex, HttpServletRequest req) {
        ApiError api = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage(), req.getRequestURI());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(api);
    }

    // 405 - Método no soportado
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ApiError> handleMethodNotSupported(HttpRequestMethodNotSupportedException ex, HttpServletRequest req) {
        ApiError api = new ApiError(HttpStatus.METHOD_NOT_ALLOWED, "Método HTTP no soportado", req.getRequestURI());
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(api);
    }

    // 500 - Errores de persistencia genéricos
    @ExceptionHandler({DataAccessException.class, SQLException.class, TransactionSystemException.class})
    public ResponseEntity<ApiError> handlePersistence(Exception ex, HttpServletRequest req) {
        ApiError api = new ApiError(HttpStatus.INTERNAL_SERVER_ERROR, "Error al acceder a la base de datos", req.getRequestURI());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(api);
    }

    // 500 - Fallback general
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneral(Exception ex, HttpServletRequest req) {
        ApiError api = new ApiError(HttpStatus.INTERNAL_SERVER_ERROR, "Ocurrió un error inesperado", req.getRequestURI());
        // Si quieres, loggea ex con un logger aquí
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(api);
    }
}
