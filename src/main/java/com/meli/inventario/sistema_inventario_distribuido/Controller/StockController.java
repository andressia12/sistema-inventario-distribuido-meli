package com.meli.inventario.sistema_inventario_distribuido.Controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.meli.inventario.sistema_inventario_distribuido.Dto.ApiResponse;
import com.meli.inventario.sistema_inventario_distribuido.Dto.StockResponseDTO;
import com.meli.inventario.sistema_inventario_distribuido.Service.StockService;
@RestController
@RequestMapping("/stock")
public class StockController extends BaseController {

	private final StockService stockService;

	public StockController(StockService stockService) {
		this.stockService = stockService;
	}

	@GetMapping("/reader/{idProducto}")
    public ResponseEntity<ApiResponse<StockResponseDTO>> readerStock(
            @PathVariable("idProducto") Integer idProducto,
            @RequestParam("idTienda") Integer idTienda,
            @RequestHeader(value = "X-Request-Id", required = false) String requestId) {

        if (idProducto == null || idProducto <= 0 || idTienda == null || idTienda <= 0) {
            throw new IllegalArgumentException("idProducto and idTienda must be positive numbers");
        }

        return executeOperation("Stock del producto encontrado satisfactoriamente",
                () -> stockService.readerStock(idProducto, idTienda, requestId));
    }

    


}


