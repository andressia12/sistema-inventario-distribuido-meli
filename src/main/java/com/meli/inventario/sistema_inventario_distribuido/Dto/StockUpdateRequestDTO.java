package com.meli.inventario.sistema_inventario_distribuido.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockUpdateRequestDTO {
    private Integer idProducto;
    private Integer idTienda;
    private Integer cantidad;
}
