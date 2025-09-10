package com.meli.inventario.sistema_inventario_distribuido.Dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * Clase genérica para respuestas estandarizadas de la API.
 * 
 * <p>Esta clase proporciona un formato consistente para todas las respuestas
 * de la API, incluyendo información de estado, códigos de error, mensajes
 * descriptivos y datos de respuesta.</p>
 * 
 * <p>Características principales:</p>
 * <ul>
 *   <li>Respuestas tipadas genéricamente para diferentes tipos de datos</li>
 *   <li>Métodos estáticos para crear respuestas comunes (success, error, etc.)</li>
 *   <li>Timestamp automático para trazabilidad</li>
 *   <li>Serialización JSON con formato de fecha personalizado</li>
 * </ul>
 * 
 * @param <T> tipo de datos contenido en la respuesta
 * @author Sistema de Inventario MELI
 * @version 1.0
 * @since 2024
 */
public class ApiResponse<T> {
    
    /** Estado de la respuesta (SUCCESS, ERROR, etc.) */
    private String status;
    
    /** Código HTTP de la respuesta */
    private int code;
    
    /** Mensaje descriptivo de la respuesta */
    private String message;
    
    /** Datos de la respuesta */
    private T data;
    
    /** Timestamp de la respuesta con formato personalizado */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;

    /**
     * Constructor por defecto que inicializa el timestamp.
     */
    public ApiResponse() {
        this.timestamp = LocalDateTime.now();
    }

    /**
     * Constructor completo para crear una respuesta personalizada.
     * 
     * @param status estado de la respuesta
     * @param code código HTTP de la respuesta
     * @param message mensaje descriptivo
     * @param data datos de la respuesta
     */
    public ApiResponse(String status, int code, String message, T data) {
        this();
        this.status = status;
        this.code = code;
        this.message = message;
        this.data = data;
    }

    /**
     * Crea una respuesta de éxito con datos.
     * 
     * @param <T> tipo de datos
     * @param data datos de la respuesta
     * @return ApiResponse con estado SUCCESS
     */
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>("SUCCESS", 200, "Operation completed successfully", data);
    }

    /**
     * Crea una respuesta de éxito con mensaje personalizado y datos.
     * 
     * @param <T> tipo de datos
     * @param message mensaje personalizado
     * @param data datos de la respuesta
     * @return ApiResponse con estado SUCCESS
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>("SUCCESS", 200, message, data);
    }

    /**
     * Crea una respuesta de error con código y mensaje personalizados.
     * 
     * @param <T> tipo de datos
     * @param code código HTTP del error
     * @param message mensaje de error
     * @return ApiResponse con estado ERROR
     */
    public static <T> ApiResponse<T> error(int code, String message) {
        return new ApiResponse<>("ERROR", code, message, null);
    }

    /**
     * Crea una respuesta de error genérico (código 500).
     * 
     * @param <T> tipo de datos
     * @param message mensaje de error
     * @return ApiResponse con estado ERROR
     */
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>("ERROR", 500, message, null);
    }

    /**
     * Crea una respuesta de recurso no encontrado (código 404).
     * 
     * @param <T> tipo de datos
     * @param message mensaje de error
     * @return ApiResponse con estado NOT_FOUND
     */
    public static <T> ApiResponse<T> notFound(String message) {
        return new ApiResponse<>("NOT_FOUND", 404, message, null);
    }

    /**
     * Crea una respuesta de petición incorrecta (código 400).
     * 
     * @param <T> tipo de datos
     * @param message mensaje de error
     * @return ApiResponse con estado BAD_REQUEST
     */
    public static <T> ApiResponse<T> badRequest(String message) {
        return new ApiResponse<>("BAD_REQUEST", 400, message, null);
    }

    // Getters and Setters
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
