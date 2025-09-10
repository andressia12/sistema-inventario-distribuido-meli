package com.meli.inventario.sistema_inventario_distribuido.Event;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StockUpdateEvent implements Serializable{
    private Integer idProducto;
    private Integer idTienda;
    private Integer cantidad;
    private String idRequest;
}
