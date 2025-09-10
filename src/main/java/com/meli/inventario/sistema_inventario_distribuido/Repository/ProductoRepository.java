package com.meli.inventario.sistema_inventario_distribuido.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.meli.inventario.sistema_inventario_distribuido.Model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {

}
