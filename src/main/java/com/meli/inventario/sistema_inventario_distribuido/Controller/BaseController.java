package com.meli.inventario.sistema_inventario_distribuido.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.meli.inventario.sistema_inventario_distribuido.Dto.ApiResponse;

public abstract class BaseController {

    /**
     * Wrapper para respuestas exitosas
     */
    protected <T> ResponseEntity<ApiResponse<T>> success(T data) {
        ApiResponse<T> response = ApiResponse.success("Operation completed successfully", data);
        return ResponseEntity.ok(response);
    }

    /**
     * Wrapper para respuestas exitosas con mensaje personalizado
     */
    protected <T> ResponseEntity<ApiResponse<T>> success(String message, T data) {
        ApiResponse<T> response = ApiResponse.success(message, data);
        return ResponseEntity.ok(response);
    }

    /**
     * Wrapper para respuestas exitosas con código HTTP personalizado
     */
    protected <T> ResponseEntity<ApiResponse<T>> success(HttpStatus status, String message, T data) {
        ApiResponse<T> response = new ApiResponse<>("SUCCESS", status.value(), message, data);
        return ResponseEntity.status(status).body(response);
    }

    /**
     * Wrapper para errores internos del servidor
     */
    protected <T> ResponseEntity<ApiResponse<T>> error(String message) {
        ApiResponse<T> response = ApiResponse.error(message);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    /**
     * Wrapper para errores con código HTTP personalizado
     */
    protected <T> ResponseEntity<ApiResponse<T>> error(HttpStatus status, String message) {
        ApiResponse<T> response = new ApiResponse<>("ERROR", status.value(), message, null);
        return ResponseEntity.status(status).body(response);
    }

    /**
     * Wrapper para errores 400 Bad Request
     */
    protected <T> ResponseEntity<ApiResponse<T>> badRequest(String message) {
        ApiResponse<T> response = ApiResponse.badRequest(message);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    /**
     * Wrapper para errores 404 Not Found
     */
    protected <T> ResponseEntity<ApiResponse<T>> notFound(String message) {
        ApiResponse<T> response = ApiResponse.notFound(message);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    /**
     * Wrapper para errores 401 Unauthorized
     */
    protected <T> ResponseEntity<ApiResponse<T>> unauthorized(String message) {
        ApiResponse<T> response = new ApiResponse<>("UNAUTHORIZED", 401, message, null);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    /**
     * Wrapper para errores 403 Forbidden
     */
    protected <T> ResponseEntity<ApiResponse<T>> forbidden(String message) {
        ApiResponse<T> response = new ApiResponse<>("FORBIDDEN", 403, message, null);
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }

    /**
     * Wrapper para errores 409 Conflict
     */
    protected <T> ResponseEntity<ApiResponse<T>> conflict(String message) {
        ApiResponse<T> response = new ApiResponse<>("CONFLICT", 409, message, null);
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    /**
     * Wrapper para errores 422 Unprocessable Entity
     */
    protected <T> ResponseEntity<ApiResponse<T>> unprocessableEntity(String message) {
        ApiResponse<T> response = new ApiResponse<>("UNPROCESSABLE_ENTITY", 422, message, null);
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(response);
    }

    /**
     * Ejecuta una operación y maneja errores automáticamente
     */
    protected <T> ResponseEntity<ApiResponse<T>> executeOperation(Operation<T> operation) {
        try {
            T result = operation.execute();
            return success(result);
        } catch (IllegalArgumentException e) {
            return badRequest(e.getMessage());
        } catch (RuntimeException e) {
            return error(e.getMessage());
        } catch (Exception e) {
            return error("An unexpected error occurred: " + e.getMessage());
        }
    }

    /**
     * Ejecuta una operación con mensaje personalizado
     */
    protected <T> ResponseEntity<ApiResponse<T>> executeOperation(String successMessage, Operation<T> operation) {
        try {
            T result = operation.execute();
            return success(successMessage, result);
        } catch (IllegalArgumentException e) {
            return badRequest(e.getMessage());
        } catch (RuntimeException e) {
            return error(e.getMessage());
        } catch (Exception e) {
            return error("An unexpected error occurred: " + e.getMessage());
        }
    }

    /**
     * Interfaz funcional para operaciones
     */
    @FunctionalInterface
    protected interface Operation<T> {
        T execute() throws Exception;
    }
}
