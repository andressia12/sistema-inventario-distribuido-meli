package com.meli.inventario.sistema_inventario_distribuido.Service;

import java.time.Instant;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import com.meli.inventario.sistema_inventario_distribuido.Event.StockUpdateEvent;
import com.meli.inventario.sistema_inventario_distribuido.Model.Inventario;
import com.meli.inventario.sistema_inventario_distribuido.Repository.StockRepository;

@Service
public class StockConsumerAsyncService {
    private final StockRepository stockRepository;

    public StockConsumerAsyncService(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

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
