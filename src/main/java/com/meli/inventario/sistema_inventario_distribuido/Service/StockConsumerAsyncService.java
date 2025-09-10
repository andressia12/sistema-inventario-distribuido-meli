package com.meli.inventario.sistema_inventario_distribuido.Service;

import java.time.Instant;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import com.meli.inventario.sistema_inventario_distribuido.Event.StockUpdateEvent;
import com.meli.inventario.sistema_inventario_distribuido.Model.Inventario;
import com.meli.inventario.sistema_inventario_distribuido.Repository.StockRepository;

/**
 * Servicio para el procesamiento asíncrono de eventos de actualización de stock.
 * 
 * <p>Este servicio actúa como consumidor de eventos RabbitMQ, procesando las actualizaciones
 * de stock que provienen de las tiendas locales y sincronizando la información
 * en la base de datos central.</p>
 * 
 * <p>Características principales:</p>
 * <ul>
 *   <li>Procesamiento asíncrono de eventos de actualización de stock</li>
 *   <li>Integración con RabbitMQ mediante @RabbitListener</li>
 *   <li>Actualización automática de la base de datos central</li>
 *   <li>Manejo de errores y validaciones de consistencia</li>
 * </ul>
 * 
 * <p>El servicio implementa el patrón de Event-Driven Architecture para mantener
 * la sincronización entre las tiendas locales y el sistema central.</p>
 * 
 * @author Sistema de Inventario MELI
 * @version 1.0
 * @since 2024
 */
@Service
public class StockConsumerAsyncService {
    private final StockRepository stockRepository;

    /**
     * Constructor del servicio consumidor de eventos.
     * 
     * @param stockRepository repositorio para operaciones de inventario
     */
    public StockConsumerAsyncService(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    /**
     * Procesa eventos de actualización de stock recibidos desde las tiendas locales.
     * 
     * <p>Este método se ejecuta automáticamente cuando se recibe un evento
     * de actualización de stock en la cola RabbitMQ configurada.</p>
     * 
     * <p>El procesamiento incluye:</p>
     * <ul>
     *   <li>Búsqueda del inventario correspondiente en la base de datos central</li>
     *   <li>Actualización de la cantidad disponible</li>
     *   <li>Actualización del timestamp de última modificación</li>
     *   <li>Persistencia de los cambios en la base de datos</li>
     * </ul>
     * 
     * <p>Si el inventario no se encuentra, se lanza una excepción que será
     * manejada por el sistema de mensajería de RabbitMQ.</p>
     * 
     * @param event evento de actualización de stock recibido desde la tienda local
     * @throws IllegalArgumentException si no se encuentra el inventario correspondiente
     * 
     * @see StockUpdateEvent
     * @see Inventario
     */
    @RabbitListener(queues = "stock.updated.queue", containerFactory = "rabbitListenerContainerFactory")
    public void onStockUpdated(StockUpdateEvent event) {
        Inventario inventario = stockRepository
                .findByProductoIdProductoAndTiendaIdTienda(event.getIdProducto(), event.getIdTienda())
                .orElseThrow(() -> new IllegalArgumentException("Inventario no encontrado en central"));
        inventario.setCantidadDisponible(event.getCantidad());
        inventario.setUltimaActualizacion(Instant.now());
        stockRepository.save(inventario);
    }
}
