package com.meli.inventario.sistema_inventario_distribuido.Repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.meli.inventario.sistema_inventario_distribuido.Model.Inventario;

public interface StockRepository extends JpaRepository<Inventario, Integer> {

    Optional<Inventario> findByProductoIdProductoAndTiendaIdTienda(Integer idProducto, Integer idTienda);

}
