package com.meli.inventario.sistema_inventario_distribuido.Model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Cliente extends Usuario{
    private String nombre;
    private String direccion;
    private String celular;
    private String email;
}
