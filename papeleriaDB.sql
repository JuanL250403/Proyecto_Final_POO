-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1:3306
-- Tiempo de generación: 26-10-2025 a las 05:13:45
-- Versión del servidor: 9.1.0
-- Versión de PHP: 8.3.14

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
CREATE DATABASE papeleriadb;
USE papeleriadb;
--

DELIMITER $$
--
-- Procedimientos
--
DROP PROCEDURE IF EXISTS `ver_detallesmovimiento`$$
CREATE DEFINER=`root`@`localhost` PROCEDURE `ver_detallesmovimiento` (IN `idMov` INT)   BEGIN
    SELECT
    MD.*,
    P.Nombre
    FROM
    movimientosdetalles MD INNER JOIN productos P
    ON MD.IDProducto = P.IDProducto
    WHERE MD.IDMovimiento = idMov;
END$$

DELIMITER ;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cargosempleados`
--

DROP TABLE IF EXISTS `cargosempleados`;
CREATE TABLE IF NOT EXISTS `cargosempleados` (
  `IDCargo` int NOT NULL AUTO_INCREMENT,
  `NombreCargo` varchar(50) NOT NULL,
  PRIMARY KEY (`IDCargo`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Volcado de datos para la tabla `cargosempleados`
--

INSERT INTO `cargosempleados` (`IDCargo`, `NombreCargo`) VALUES
(1, 'administrador'),
(2, 'vendedor'),
(3, 'almacenista');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `categoriasmovimiento`
--

DROP TABLE IF EXISTS `categoriasmovimiento`;
CREATE TABLE IF NOT EXISTS `categoriasmovimiento` (
  `IDCategoriaMovimiento` int NOT NULL AUTO_INCREMENT,
  `NombreCategoria` varchar(25) NOT NULL,
  `TipoMovimiento` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  PRIMARY KEY (`IDCategoriaMovimiento`),
  UNIQUE KEY `NombreCategoria` (`NombreCategoria`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Volcado de datos para la tabla `categoriasmovimiento`
--

INSERT INTO `categoriasmovimiento` (`IDCategoriaMovimiento`, `NombreCategoria`, `TipoMovimiento`) VALUES
(1, 'Compra a vendedor', 'ENTRADA'),
(2, 'Devolución de cliente', 'ENTRADA'),
(3, 'Donación', 'ENTRADA'),
(4, 'Transferencia recibida', 'ENTRADA'),
(5, 'Transferencia enviada', 'SALIDA'),
(6, 'Venta', 'SALIDA'),
(7, 'Devolución a proveedor', 'SALIDA'),
(8, 'Merma o deterioro', 'SALIDA'),
(9, 'Consumo interno', 'SALIDA');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `categoriasproductos`
--

DROP TABLE IF EXISTS `categoriasproductos`;
CREATE TABLE IF NOT EXISTS `categoriasproductos` (
  `IDCategoria` int NOT NULL AUTO_INCREMENT,
  `NombreCategoria` varchar(25) NOT NULL,
  PRIMARY KEY (`IDCategoria`),
  UNIQUE KEY `NombreCategoria` (`NombreCategoria`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Volcado de datos para la tabla `categoriasproductos`
--

INSERT INTO `categoriasproductos` (`IDCategoria`, `NombreCategoria`) VALUES
(4, 'Arte'),
(2, 'Cuadernos'),
(5, 'Escolares'),
(1, 'Escritura'),
(3, 'Oficina');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `empleados`
--

DROP TABLE IF EXISTS `empleados`;
CREATE TABLE IF NOT EXISTS `empleados` (
  `IDEmpleado` char(6) NOT NULL,
  `Nombres` varchar(35) NOT NULL,
  `Contrasenia` text NOT NULL,
  `IDCargo` int NOT NULL,
  PRIMARY KEY (`IDEmpleado`),
  KEY `FK_Empleados_Cargos` (`IDCargo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Volcado de datos para la tabla `empleados`
--

INSERT INTO `empleados` (`IDEmpleado`, `Nombres`, `Contrasenia`, `IDCargo`) VALUES
('B22076', 'William Bonilla', 'wb54321', 3),
('LL2500', 'Ana Lopez', '12345', 3),
('LM2504', 'Juan Leiva', 'passwordseguro', 1),
('MG2502', 'Valerie Montano', 'vendedora12', 2),
('ML7892', 'Manuel Leiva', '1233', 1),
('RR2419', 'Brandon Reyes', 'reyes24', 2);

-- --------------------------------------------------------

--
-- Estructura Stand-in para la vista `listado_productos`
-- (Véase abajo para la vista actual)
--
DROP VIEW IF EXISTS `listado_productos`;
CREATE TABLE IF NOT EXISTS `listado_productos` (
`IDProducto` char(8)
,`PrecioUnitario` decimal(10,2)
,`PrecioVenta` decimal(10,2)
,`Cantidad` int
,`CantidadMinima` int
,`Activo` tinyint(1)
,`Nombre` varchar(40)
,`ValorTotal` decimal(12,2)
,`NombreMarca` varchar(25)
,`NombreCategoria` varchar(25)
,`NombreCompania` varchar(100)
);

-- --------------------------------------------------------

--
-- Estructura Stand-in para la vista `lista_movimientoinventario`
-- (Véase abajo para la vista actual)
--
DROP VIEW IF EXISTS `lista_movimientoinventario`;
CREATE TABLE IF NOT EXISTS `lista_movimientoinventario` (
`IDMovimiento` int
,`IDEmpleado` char(6)
,`IDCategoriaMovimiento` int
,`FechaMovimiento` datetime
,`NombreCategoria` varchar(25)
,`TipoMovimiento` varchar(10)
,`Nombres` varchar(35)
);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `marcas`
--

DROP TABLE IF EXISTS `marcas`;
CREATE TABLE IF NOT EXISTS `marcas` (
  `IDMarca` int NOT NULL AUTO_INCREMENT,
  `NombreMarca` varchar(25) NOT NULL,
  PRIMARY KEY (`IDMarca`),
  UNIQUE KEY `NombreMarca` (`NombreMarca`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Volcado de datos para la tabla `marcas`
--

INSERT INTO `marcas` (`IDMarca`, `NombreMarca`) VALUES
(10, 'Artesco'),
(1, 'BIC'),
(4, 'Faber-Castell'),
(5, 'Papermate'),
(8, 'Pentel'),
(2, 'Pilot'),
(6, 'Sharpie'),
(3, 'Stabilo'),
(7, 'Staedtler'),
(9, 'Uni-ball');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `movimientosdetalles`
--

DROP TABLE IF EXISTS `movimientosdetalles`;
CREATE TABLE IF NOT EXISTS `movimientosdetalles` (
  `IDMovimientoDetalles` int NOT NULL AUTO_INCREMENT,
  `IDMovimiento` int NOT NULL,
  `IDProducto` char(8) NOT NULL,
  `Cantidad` smallint NOT NULL,
  `PrecioUnitario` decimal(10,2) NOT NULL,
  `Subtotal` decimal(12,2) GENERATED ALWAYS AS ((`Cantidad` * `PrecioUnitario`)) STORED,
  `PorcentajeIVA` decimal(5,2) DEFAULT '13.00',
  `IVA` decimal(12,2) GENERATED ALWAYS AS (((`Cantidad` * `PrecioUnitario`) * (`PorcentajeIVA` / 100))) STORED,
  `Total` decimal(12,2) GENERATED ALWAYS AS (((`Cantidad` * `PrecioUnitario`) * (1 + (`PorcentajeIVA` / 100)))) STORED,
  PRIMARY KEY (`IDMovimientoDetalles`),
  KEY `FK_Detalles_Movimientos` (`IDMovimiento`),
  KEY `FK_Detalles_Productos` (`IDProducto`)
) ;

--
-- Volcado de datos para la tabla `movimientosdetalles`
--

INSERT INTO `movimientosdetalles` (`IDMovimientoDetalles`, `IDMovimiento`, `IDProducto`, `Cantidad`, `PrecioUnitario`, `PorcentajeIVA`) VALUES
(76, 1, 'PROD0001', 50, 0.30, 13.00),
(77, 1, 'PROD0003', 25, 1.00, 13.00),
(78, 2, 'PROD0002', 10, 1.50, 13.00),
(79, 2, 'PROD0005', 15, 0.15, 13.00),
(80, 3, 'PROD0007', 20, 0.20, 0.00),
(81, 3, 'PROD0009', 15, 0.40, 0.00),
(82, 4, 'PROD0004', 8, 1.50, 13.00),
(83, 4, 'PROD0010', 3, 2.00, 13.00),
(84, 5, 'PROD0006', 12, 0.80, 0.00),
(85, 6, 'PROD0008', 5, 1.20, 0.00),
(86, 6, 'PROD0015', 8, 1.50, 0.00),
(87, 7, 'PROD0016', 10, 1.00, 0.00),
(88, 8, 'PROD0001', 5, 0.30, 0.00),
(89, 9, 'PROD0005', 3, 0.15, 0.00),
(90, 9, 'PROD0017', 2, 2.00, 0.00),
(91, 11, 'PROD0001', 12, 0.60, 13.00),
(92, 12, 'PROD0001', 20, 0.60, 13.00),
(93, 12, 'PROD0002', 10, 1.70, 13.00),
(94, 12, 'PROD0003', 5, 2.00, 13.00),
(98, 16, 'PROD0001', 140, 0.60, 13.00),
(99, 16, 'PROD0002', 70, 1.70, 13.00),
(100, 16, 'PROD0003', 35, 2.00, 13.00),
(102, 18, 'PROD0003', 12, 2.00, 13.00),
(103, 18, 'PROD0007', 6, 0.45, 13.00),
(104, 19, 'PROD0009', 21, 0.85, 0.00),
(105, 19, 'PROD0010', 7, 4.00, 0.00),
(109, 44, 'PROD0008', 5, 2.50, 13.00),
(110, 44, 'PROD0009', 5, 0.85, 13.00),
(111, 45, 'PROD0005', 12, 0.35, 13.00),
(112, 45, 'PROD0007', 27, 0.45, 13.00),
(113, 46, 'PROD0007', 1, 0.45, 13.00),
(114, 46, 'PROD0004', 2, 3.00, 13.00),
(115, 46, 'PROD0010', 4, 4.00, 13.00),
(116, 47, 'PROD0004', 2, 3.00, 13.00),
(117, 47, 'PROD0007', 12, 0.45, 13.00),
(118, 48, 'PROD0003', 60, 2.00, 13.00),
(119, 48, 'PROD0001', 222, 0.60, 13.00),
(120, 49, 'PROD0010', 5, 4.00, 13.00),
(121, 49, 'PROD0009', 13, 0.85, 13.00),
(122, 50, 'PROD0010', 3, 4.00, 13.00),
(123, 50, 'PROD0009', 1, 0.85, 13.00),
(124, 51, 'PROD0009', 1, 0.85, 0.00),
(125, 51, 'PROD0005', 12, 0.35, 0.00),
(126, 52, 'PROD0008', 2, 2.50, 13.00),
(127, 52, 'PROD0007', 2, 0.45, 13.00),
(128, 52, 'PROD0009', 6, 0.85, 13.00);

--
-- Disparadores `movimientosdetalles`
--
DROP TRIGGER IF EXISTS `actualizar_inventario_despues_movimiento`;
DELIMITER $$
CREATE TRIGGER `actualizar_inventario_despues_movimiento` AFTER INSERT ON `movimientosdetalles` FOR EACH ROW BEGIN
    DECLARE tipo_mov VARCHAR(10);
    

    SELECT cm.TipoMovimiento INTO tipo_mov
    FROM categoriasmovimiento cm
    INNER JOIN movimientosinvetario mi ON cm.IDCategoriaMovimiento = mi.IDCategoriaMovimiento
    WHERE mi.IDMovimiento = NEW.IDMovimiento;
    

    IF tipo_mov = 'ENTRADA' THEN

        UPDATE productos 
        SET Cantidad = Cantidad + NEW.Cantidad 
        WHERE IDProducto = NEW.IDProducto;
    ELSEIF tipo_mov = 'SALIDA' THEN

        UPDATE productos 
        SET Cantidad = Cantidad - NEW.Cantidad 
        WHERE IDProducto = NEW.IDProducto;
    END IF;
END
$$
DELIMITER ;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `movimientosinvetario`
--

DROP TABLE IF EXISTS `movimientosinvetario`;
CREATE TABLE IF NOT EXISTS `movimientosinvetario` (
  `IDMovimiento` int NOT NULL AUTO_INCREMENT,
  `IDEmpleado` char(6) NOT NULL,
  `IDCategoriaMovimiento` int DEFAULT NULL,
  `FechaMovimiento` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`IDMovimiento`),
  KEY `FK_Movimientos_Empleados` (`IDEmpleado`),
  KEY `FK_Movimientos_Categorias` (`IDCategoriaMovimiento`)
) ENGINE=InnoDB AUTO_INCREMENT=53 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Volcado de datos para la tabla `movimientosinvetario`
--

INSERT INTO `movimientosinvetario` (`IDMovimiento`, `IDEmpleado`, `IDCategoriaMovimiento`, `FechaMovimiento`) VALUES
(1, 'LM2504', 1, '2025-02-20 09:30:00'),
(2, 'RR2419', 6, '2025-03-20 10:15:00'),
(3, 'B22076', 2, '2025-04-21 11:00:00'),
(4, 'MG2502', 6, '2025-10-21 14:20:00'),
(5, 'LL2500', 3, '2025-10-22 08:45:00'),
(6, 'LM2504', 5, '2025-01-22 10:30:00'),
(7, 'B22076', 4, '2025-06-22 11:15:00'),
(8, 'LL2500', 7, '2025-08-22 13:45:00'),
(9, 'B22076', 8, '2025-10-22 15:20:00'),
(11, 'LM2504', 1, '2025-09-25 00:00:00'),
(12, 'LM2504', 9, '2025-03-25 00:00:00'),
(13, 'LM2504', 6, '2025-02-25 00:00:00'),
(14, 'LM2504', 5, '2025-10-25 00:00:00'),
(15, 'LM2504', 5, '2025-10-25 00:00:00'),
(16, 'LM2504', 6, '2025-07-25 00:00:00'),
(18, 'MG2502', 6, '2025-06-25 00:00:00'),
(19, 'LM2504', 2, '2025-10-25 00:00:00'),
(20, 'LM2504', 1, '2025-01-15 10:30:00'),
(21, 'MG2502', 6, '2025-01-20 14:15:00'),
(22, 'RR2419', 6, '2025-02-10 11:20:00'),
(23, 'B22076', 2, '2025-02-18 09:45:00'),
(24, 'LL2500', 3, '2025-03-05 08:30:00'),
(25, 'LM2504', 1, '2025-03-22 16:00:00'),
(26, 'MG2502', 6, '2025-04-12 13:25:00'),
(27, 'B22076', 4, '2025-04-28 10:10:00'),
(28, 'RR2419', 6, '2025-05-08 15:40:00'),
(29, 'LL2500', 7, '2025-05-19 11:55:00'),
(30, 'LM2504', 1, '2025-06-14 09:20:00'),
(31, 'MG2502', 6, '2025-06-25 14:30:00'),
(32, 'B22076', 8, '2025-07-03 08:15:00'),
(33, 'RR2419', 6, '2025-07-17 12:45:00'),
(34, 'LL2500', 3, '2025-08-09 10:50:00'),
(35, 'LM2504', 5, '2025-08-21 15:25:00'),
(36, 'MG2502', 6, '2025-09-11 13:10:00'),
(37, 'B22076', 2, '2025-09-26 09:35:00'),
(38, 'RR2419', 6, '2025-10-03 11:40:00'),
(39, 'LL2500', 9, '2025-10-17 14:20:00'),
(40, 'LM2504', 1, '2025-11-07 10:15:00'),
(41, 'MG2502', 6, '2025-11-19 16:05:00'),
(42, 'B22076', 4, '2025-12-05 08:50:00'),
(43, 'RR2419', 6, '2025-12-22 13:35:00'),
(44, 'LM2504', 6, '2025-10-25 00:00:00'),
(45, 'LM2504', 6, '2025-10-25 00:00:00'),
(46, 'LM2504', 6, '2025-04-25 00:00:00'),
(47, 'LM2504', 6, '2025-10-25 00:00:00'),
(48, 'B22076', 1, '2025-06-25 00:00:00'),
(49, 'LM2504', 6, '2025-10-25 00:00:00'),
(50, 'LM2504', 6, '2025-11-25 00:00:00'),
(51, 'LM2504', 2, '2025-12-25 00:00:00'),
(52, 'LM2504', 6, '2025-11-25 00:00:00');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `productos`
--

DROP TABLE IF EXISTS `productos`;
CREATE TABLE IF NOT EXISTS `productos` (
  `IDProducto` char(8) NOT NULL,
  `PrecioUnitario` decimal(10,2) NOT NULL,
  `PrecioVenta` decimal(10,2) DEFAULT NULL,
  `Cantidad` int DEFAULT NULL,
  `CantidadMinima` int DEFAULT '5',
  `Activo` tinyint(1) DEFAULT '1',
  `Nombre` varchar(40) NOT NULL,
  `ValorTotal` decimal(12,2) GENERATED ALWAYS AS ((`PrecioUnitario` * `Cantidad`)) STORED,
  `IDMarca` int NOT NULL,
  `IDCategoria` int NOT NULL,
  `IDProveedor` int NOT NULL,
  PRIMARY KEY (`IDProducto`),
  KEY `FK_Productos_Marcas` (`IDMarca`),
  KEY `FK_Productos_Categorias` (`IDCategoria`),
  KEY `FK_Productos_Proveedores` (`IDProveedor`)
) ;

--
-- Volcado de datos para la tabla `productos`
--

INSERT INTO `productos` (`IDProducto`, `PrecioUnitario`, `PrecioVenta`, `Cantidad`, `CantidadMinima`, `Activo`, `Nombre`, `IDMarca`, `IDCategoria`, `IDProveedor`) VALUES
('PROD0001', 0.30, 0.60, 232, 15, 1, 'Lapicero BIC Verde', 1, 1, 1),
('PROD0002', 1.50, 1.70, 10, 15, 0, 'Lapiz', 1, 2, 2),
('PROD0003', 1.00, 2.00, 63, 5, 1, 'Resaltador Stabilo Amarillo', 1, 2, 1),
('PROD0004', 1.50, 3.00, 56, 1, 1, 'Cuaderno Faber 100 hojas', 1, 4, 1),
('PROD0005', 0.15, 0.35, 200, 30, 1, 'Borrador Papermate', 5, 3, 1),
('PROD0006', 0.80, 1.50, 40, 10, 1, 'Marcador Sharpie Negro', 6, 1, 3),
('PROD0007', 0.20, 0.45, 102, 25, 1, 'Lápiz Staedtler HB', 7, 1, 2),
('PROD0008', 1.20, 2.50, 23, 5, 1, 'Corrector Pentel', 8, 3, 3),
('PROD0009', 0.40, 0.85, 67, 15, 1, 'Lapicero Uni-ball Rojo', 9, 1, 1),
('PROD0010', 2.00, 4.00, 20, 5, 1, 'Tijeras Artesco', 10, 3, 2),
('PROD0015', 1.50, 3.00, 50, 10, 1, 'Tijeras escolares', 1, 3, 1),
('PROD0016', 1.00, 2.00, 12, 2, 0, 'Lapiz especial', 1, 5, 2),
('PROD0017', 2.00, 3.00, 6, 3, 1, 'Borrador especial', 1, 5, 2),
('PROD0018', 0.25, 0.35, 100, 20, 0, 'Lapicero Uni-ball Negro', 1, 5, 2);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `proveedores`
--

DROP TABLE IF EXISTS `proveedores`;
CREATE TABLE IF NOT EXISTS `proveedores` (
  `IDProveedor` int NOT NULL AUTO_INCREMENT,
  `NombreCompania` varchar(100) NOT NULL,
  `NombreContacto` varchar(100) DEFAULT NULL,
  `Telefono` varchar(20) DEFAULT NULL,
  `Email` varchar(65) DEFAULT NULL,
  PRIMARY KEY (`IDProveedor`),
  UNIQUE KEY `Email` (`Email`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Volcado de datos para la tabla `proveedores`
--

INSERT INTO `proveedores` (`IDProveedor`, `NombreCompania`, `NombreContacto`, `Telefono`, `Email`) VALUES
(1, 'Distribuidora Central', 'Ana López', '2222-3333', 'ventas@distcentral.com'),
(2, 'Papelería Mayorista', 'Roberto Silva', '2222-4444', 'contacto@papelmay.com'),
(3, 'Importadora Global', 'Laura Ramírez', '2222-5555', 'info@impglobal.com');

-- --------------------------------------------------------

--
-- Estructura para la vista `listado_productos`
--
DROP TABLE IF EXISTS `listado_productos`;

DROP VIEW IF EXISTS `listado_productos`;
CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `listado_productos`  AS SELECT `p`.`IDProducto` AS `IDProducto`, `p`.`PrecioUnitario` AS `PrecioUnitario`, `p`.`PrecioVenta` AS `PrecioVenta`, `p`.`Cantidad` AS `Cantidad`, `p`.`CantidadMinima` AS `CantidadMinima`, `p`.`Activo` AS `Activo`, `p`.`Nombre` AS `Nombre`, `p`.`ValorTotal` AS `ValorTotal`, `m`.`NombreMarca` AS `NombreMarca`, `c`.`NombreCategoria` AS `NombreCategoria`, `pr`.`NombreCompania` AS `NombreCompania` FROM (((`productos` `p` join `categoriasproductos` `c` on((`p`.`IDCategoria` = `c`.`IDCategoria`))) join `marcas` `m` on((`p`.`IDMarca` = `m`.`IDMarca`))) join `proveedores` `pr` on((`p`.`IDProveedor` = `pr`.`IDProveedor`))) ;

-- --------------------------------------------------------

--
-- Estructura para la vista `lista_movimientoinventario`
--
DROP TABLE IF EXISTS `lista_movimientoinventario`;

DROP VIEW IF EXISTS `lista_movimientoinventario`;
CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `lista_movimientoinventario`  AS SELECT `mi`.`IDMovimiento` AS `IDMovimiento`, `mi`.`IDEmpleado` AS `IDEmpleado`, `mi`.`IDCategoriaMovimiento` AS `IDCategoriaMovimiento`, `mi`.`FechaMovimiento` AS `FechaMovimiento`, `cm`.`NombreCategoria` AS `NombreCategoria`, `cm`.`TipoMovimiento` AS `TipoMovimiento`, `e`.`Nombres` AS `Nombres` FROM ((`movimientosinvetario` `mi` join `categoriasmovimiento` `cm` on((`mi`.`IDCategoriaMovimiento` = `cm`.`IDCategoriaMovimiento`))) join `empleados` `e` on((`mi`.`IDEmpleado` = `e`.`IDEmpleado`))) ;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `empleados`
--
ALTER TABLE `empleados`
  ADD CONSTRAINT `FK_Empleados_Cargos` FOREIGN KEY (`IDCargo`) REFERENCES `cargosempleados` (`IDCargo`);

--
-- Filtros para la tabla `movimientosdetalles`
--
ALTER TABLE `movimientosdetalles`
  ADD CONSTRAINT `FK_Detalles_Movimientos` FOREIGN KEY (`IDMovimiento`) REFERENCES `movimientosinvetario` (`IDMovimiento`) ON DELETE CASCADE,
  ADD CONSTRAINT `FK_Detalles_Productos` FOREIGN KEY (`IDProducto`) REFERENCES `productos` (`IDProducto`);

--
-- Filtros para la tabla `movimientosinvetario`
--
ALTER TABLE `movimientosinvetario`
  ADD CONSTRAINT `FK_Movimientos_Categorias` FOREIGN KEY (`IDCategoriaMovimiento`) REFERENCES `categoriasmovimiento` (`IDCategoriaMovimiento`),
  ADD CONSTRAINT `FK_Movimientos_Empleados` FOREIGN KEY (`IDEmpleado`) REFERENCES `empleados` (`IDEmpleado`);

--
-- Filtros para la tabla `productos`
--
ALTER TABLE `productos`
  ADD CONSTRAINT `FK_Productos_Categorias` FOREIGN KEY (`IDCategoria`) REFERENCES `categoriasproductos` (`IDCategoria`),
  ADD CONSTRAINT `FK_Productos_Marcas` FOREIGN KEY (`IDMarca`) REFERENCES `marcas` (`IDMarca`),
  ADD CONSTRAINT `FK_Productos_Proveedores` FOREIGN KEY (`IDProveedor`) REFERENCES `proveedores` (`IDProveedor`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
