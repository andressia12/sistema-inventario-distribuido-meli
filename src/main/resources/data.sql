-- Productos
INSERT INTO producto (nombre, descripcion, precio) VALUES 
('Computador', 'Computador de 14 pulgadas', 1200.00),
('Mouse', 'Mouse inalámbrico', 25.50),
('Teclado', 'Teclado mecánico', 75.00);

-- Tiendas
INSERT INTO tienda (nombre, ubicacion) VALUES
('Tienda 1', 'Ciudad Central'),
('Tienda 2', 'Zona Norte'),
('Tienda 3', 'Zona Sur');

-- Inventario
INSERT INTO inventario (id_producto, id_tienda, cantidad_disponible, ultima_actualizacion) VALUES
(1, 1, 20, CURRENT_TIMESTAMP),
(1, 2, 5, CURRENT_TIMESTAMP),
(2, 1, 100, CURRENT_TIMESTAMP),
(2, 3, 40, CURRENT_TIMESTAMP),
(3, 1, 15, CURRENT_TIMESTAMP),
(3, 2, 7, CURRENT_TIMESTAMP);

