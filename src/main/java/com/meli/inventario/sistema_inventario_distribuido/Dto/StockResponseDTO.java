package com.meli.inventario.sistema_inventario_distribuido.Dto;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockResponseDTO {
    private Integer idProducto;
    private Integer idTienda;
    private String nombreProducto;
    private Integer cantidadDisponible;
    private Instant ultimaActualizacion;
}
