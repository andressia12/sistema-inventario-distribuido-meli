package com.meli.inventario.sistema_inventario_distribuido.Service;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.meli.inventario.sistema_inventario_distribuido.Dto.StockResponseDTO;
import com.meli.inventario.sistema_inventario_distribuido.Model.Inventario;
import com.meli.inventario.sistema_inventario_distribuido.Model.Producto;
import com.meli.inventario.sistema_inventario_distribuido.Repository.ProductoRepository;
import com.meli.inventario.sistema_inventario_distribuido.Repository.StockRepository;
@Service
public class StockService {

	private final StockRepository stockRepository;
	private final ProductoRepository productoRepository;

	public StockService(StockRepository stockRepository, ProductoRepository productRepository) {
        this.stockRepository = stockRepository;
		this.productoRepository = productRepository;
        }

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


