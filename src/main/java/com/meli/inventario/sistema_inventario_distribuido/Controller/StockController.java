package com.meli.inventario.sistema_inventario_distribuido.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.meli.inventario.sistema_inventario_distribuido.Config.JwtUtil;
import com.meli.inventario.sistema_inventario_distribuido.Service.StockService;

@RestController
@RequestMapping("/stock")
public class StockController {

	private final StockService stockService;

	public StockController(StockService stockService) {
		this.stockService = stockService;
	}

	@GetMapping("/ping")
	public String ping() {
		return stockService.health();
	}

	@GetMapping("/token/generate")
    public String generateToken() {
        return JwtUtil.generateToken("user-meli");
    }
}


