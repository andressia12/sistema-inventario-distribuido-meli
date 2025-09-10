package com.meli.inventario.sistema_inventario_distribuido.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;

import com.meli.inventario.sistema_inventario_distribuido.Config.JwtUtil;
import com.meli.inventario.sistema_inventario_distribuido.Dto.ApiResponse;

@RestController
@RequestMapping("/user")
public class UserController extends BaseController {

    @GetMapping("/token/generate")
    public ResponseEntity<ApiResponse<String>> generateToken() {
        return executeOperation("Token generated successfully", () -> JwtUtil.generateToken("user-meli"));
    }

    @GetMapping("/info")
    public ResponseEntity<ApiResponse<String>> getUserInfo() {
        return executeOperation("User information retrieved", () -> "user-meli");
    }
}
