package com.meli.inventario.sistema_inventario_distribuido.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;

import com.meli.inventario.sistema_inventario_distribuido.Config.JwtUtil;
import com.meli.inventario.sistema_inventario_distribuido.Dto.ApiResponse;

/**
 * Controlador REST para la gestión de usuarios y autenticación.
 * 
 * <p>Este controlador maneja las operaciones relacionadas con la autenticación
 * y gestión de usuarios del sistema central de inventario.</p>
 * 
 * <p>Funcionalidades principales:</p>
 * <ul>
 *   <li>Generación de tokens JWT para autenticación</li>
 *   <li>Consulta de información de usuario</li>
 *   <li>Integración con el sistema de seguridad JWT</li>
 * </ul>
 * 
 * <p>Los tokens generados son utilizados para autenticar las peticiones
 * a los endpoints protegidos del sistema.</p>
 * 
 * @author Sistema de Inventario MELI
 * @version 1.0
 * @since 2024
 */
@RestController
@RequestMapping("/user")
public class UserController extends BaseController {

    /**
     * Genera un token JWT para autenticación de usuario.
     * 
     * <p>Este endpoint genera un token JWT válido que puede ser utilizado
     * para autenticar peticiones a los endpoints protegidos del sistema.</p>
     * 
     * <p>El token generado contiene información del usuario y tiene una
     * duración de vida configurada en el sistema de seguridad.</p>
     * 
     * @return ResponseEntity con el token JWT generado
     * 
     * @see JwtUtil#generateToken(String)
     * @see ApiResponse
     */
    @GetMapping("/token/generate")
    public ResponseEntity<ApiResponse<String>> generateToken() {
        return executeOperation("Token generated successfully", () -> JwtUtil.generateToken("user-meli"));
    }

    /**
     * Obtiene la información del usuario autenticado.
     * 
     * <p>Este endpoint devuelve información básica del usuario actual,
     * incluyendo el identificador de usuario.</p>
     * 
     * <p>En una implementación completa, este endpoint podría consultar
     * información adicional del usuario desde una base de datos.</p>
     * 
     * @return ResponseEntity con la información del usuario
     * 
     * @see ApiResponse
     */
    @GetMapping("/info")
    public ResponseEntity<ApiResponse<String>> getUserInfo() {
        return executeOperation("User information retrieved", () -> "user-meli");
    }
}
