package com.meli.inventario.sistema_inventario_distribuido.Service;

import java.time.Instant;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.meli.inventario.sistema_inventario_distribuido.Dto.StockResponseDTO;
import com.meli.inventario.sistema_inventario_distribuido.Dto.StockUpdateRequestDTO;
import com.meli.inventario.sistema_inventario_distribuido.Event.StockUpdateEvent;
import com.meli.inventario.sistema_inventario_distribuido.Model.Inventario;
import com.meli.inventario.sistema_inventario_distribuido.Model.Producto;
import com.meli.inventario.sistema_inventario_distribuido.Repository.ProductoRepository;
import com.meli.inventario.sistema_inventario_distribuido.Repository.StockRepository;

/**
 * Servicio para la gestión centralizada de operaciones de stock.
 * 
 * <p>Este servicio maneja las operaciones de lectura de inventario desde el sistema central,
 * proporcionando una vista consolidada del stock distribuido entre múltiples tiendas.</p>
 * 
 * <p>Características principales:</p>
 * <ul>
 *   <li>Consultas de stock por producto y tienda específica</li>
 *   <li>Integración con repositorios JPA para acceso a datos</li>
 *   <li>Validación de existencia de productos y tiendas</li>
 *   <li>Construcción de respuestas DTO con información completa</li>
 * </ul>
 * 
 * <p>El servicio implementa el patrón CP (Consistencia y Particionamiento) del teorema CAP,
 * priorizando la consistencia de datos sobre la disponibilidad.</p>
 * 
 * @author Sistema de Inventario MELI
 * @version 1.0
 * @since 2024
 */
@Service
public class StockService {

	private final StockRepository stockRepository;
	private final ProductoRepository productoRepository;
    private final RabbitTemplate rabbitTemplate;

	/**
	 * Constructor del servicio de stock central.
	 * 
	 * @param stockRepository repositorio para operaciones de inventario
	 * @param productRepository repositorio para operaciones de productos
	 * @param rabbitTemplate template para envío de mensajes RabbitMQ
	 */
	public StockService(StockRepository stockRepository, ProductoRepository productRepository, RabbitTemplate rabbitTemplate) {
        this.stockRepository = stockRepository;
		this.productoRepository = productRepository;
        this.rabbitTemplate = rabbitTemplate;
    }

	/**
	 * Consulta el stock de un producto específico en una tienda determinada.
	 * 
	 * <p>Este método realiza una consulta completa que incluye:</p>
	 * <ul>
	 *   <li>Validación de parámetros de entrada</li>
	 *   <li>Búsqueda del inventario por producto y tienda</li>
	 *   <li>Obtención de información detallada del producto</li>
	 *   <li>Construcción de la respuesta DTO con todos los datos</li>
	 * </ul>
	 * 
	 * <p>La consulta se realiza contra la base de datos central que mantiene
	 * la información consolidada de todas las tiendas del sistema.</p>
	 * 
	 * @param idProducto identificador único del producto a consultar
	 * @param idTienda identificador único de la tienda donde consultar el stock
	 * @param requestId identificador único de la petición para trazabilidad (opcional)
	 * @return StockResponseDTO con la información completa del stock
	 * @throws IllegalArgumentException si los parámetros no son válidos o no se encuentra el stock
	 * 
	 * @see StockResponseDTO
	 * @see Inventario
	 * @see Producto
	 */
	public StockResponseDTO readerStock(Integer idProducto, Integer idTienda, String requestId) {

        if (idProducto == null || idProducto <= 0 || idTienda == null || idTienda <= 0) {
            throw new IllegalArgumentException("idProducto and idTienda must be positive numbers");
        }

        Inventario stock = stockRepository.findByProductoIdProductoAndTiendaIdTienda(idProducto, idTienda)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Stock not found for idProducto=" + idProducto + " and idTienda=" + idTienda
                ));

		Producto producto = productoRepository.findById(idProducto)
		        .orElseThrow(() -> new IllegalArgumentException("Product not found with id=" + idProducto));

        return new StockResponseDTO(
                stock.getProducto().getIdProducto(),
                stock.getTienda().getIdTienda(),
                producto.getNombre(),
                stock.getCantidadDisponible(),
                stock.getUltimaActualizacion() != null ? stock.getUltimaActualizacion() : Instant.now()
        );
    }


    



}


