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

/**
 * Controlador REST para la gestión centralizada de inventario.
 * 
 * <p>Este controlador maneja las operaciones de lectura de stock desde el sistema central,
 * proporcionando una vista consolidada del inventario distribuido entre múltiples tiendas.</p>
 * 
 * <p>El sistema central implementa el patrón CP (Consistencia y Particionamiento) del teorema CAP,
 * priorizando la consistencia de datos sobre la disponibilidad en caso de particionamiento de red.</p>
 * 
 * <p>Características principales:</p>
 * <ul>
 *   <li>Consulta de stock por producto y tienda específica</li>
 *   <li>Integración con autenticación JWT</li>
 *   <li>Respuestas estandarizadas con ApiResponse</li>
 *   <li>Manejo de errores centralizado</li>
 * </ul>
 * 
 * @author Sistema de Inventario MELI
 * @version 1.0
 * @since 2024
 */
@RestController
@RequestMapping("/stock")
public class StockController extends BaseController {

	private final StockService stockService;

	/**
	 * Constructor del controlador de stock central.
	 * 
	 * @param stockService servicio para la gestión de operaciones de stock centralizadas
	 */
	public StockController(StockService stockService) {
		this.stockService = stockService;
	}

	/**
	 * Consulta el stock de un producto específico en una tienda determinada.
	 * 
	 * <p>Este endpoint proporciona información detallada sobre la disponibilidad
	 * de un producto en una tienda específica, incluyendo:</p>
	 * <ul>
	 *   <li>ID del producto y tienda</li>
	 *   <li>Nombre del producto</li>
	 *   <li>Cantidad disponible actual</li>
	 *   <li>Fecha de última actualización</li>
	 * </ul>
	 * 
	 * <p>La consulta se realiza contra la base de datos central que mantiene
	 * la información consolidada de todas las tiendas del sistema.</p>
	 * 
	 * @param idProducto identificador único del producto a consultar
	 * @param idTienda identificador único de la tienda donde consultar el stock
	 * @param requestId identificador único de la petición para trazabilidad (opcional)
	 * @return ResponseEntity con la información del stock del producto
	 * @throws IllegalArgumentException si el ID del producto o tienda no son válidos
	 * @throws IllegalArgumentException si no se encuentra el stock para el producto y tienda especificados
	 * 
	 * @see StockResponseDTO
	 * @see ApiResponse
	 */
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


