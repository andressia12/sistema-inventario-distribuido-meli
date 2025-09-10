package com.meli.inventario.sistema_inventario_distribuido.Dto;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la respuesta de consulta de stock.
 * 
 * <p>Este DTO encapsula toda la información relacionada con el stock de un producto
 * en una tienda específica, incluyendo datos del producto y del inventario.</p>
 * 
 * <p>Utilizado principalmente en las respuestas de los endpoints de consulta
 * de stock del sistema central de inventario.</p>
 * 
 * @author Sistema de Inventario MELI
 * @version 1.0
 * @since 2024
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockResponseDTO {
    /** Identificador único del producto */
    private Integer idProducto;
    
    /** Identificador único de la tienda */
    private Integer idTienda;
    
    /** Nombre del producto */
    private String nombreProducto;
    
    /** Cantidad disponible en stock */
    private Integer cantidadDisponible;
    
    /** Timestamp de la última actualización del stock */
    private Instant ultimaActualizacion;
}
