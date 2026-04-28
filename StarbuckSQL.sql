drop database if exists starbucks;
create database starbucks;
use starbucks;

create table Seccion (
	id int auto_increment primary key,
    nombre char(30) unique not null
);

create table Categoria (
	id int auto_increment primary key,
    nombre char(30) unique not null,
    id_seccion int references Seccion(id)
);

  create table Producto (
  id int auto_increment primary key,
  id_categoria int references Categoria(id),
  nombre char(30) not null,
  descripcion char(200) not null,
  estado char(30) not null);
  
  
  create table Producto_presentacion(
	id int auto_increment primary key,
    id_producto int references Producto(id_producto),
	presentacion char(20) not null,
	precio decimal(10,2) not null, 
    stock int not null
  );
  
  create table Documento (
	id int auto_increment primary key,
    tipo char(10) not null	
  );
  
  create table Usuario (
  id int auto_increment primary key,
  Correo char(50) not null,
  passwordd char(30) not null,
  nombres char(30) not null,
  apellidos	 char(30) not null,
  id_documneto int references Documento(id),
  numero_documento char(30) not null,
  cumpleaños date,
  fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);


INSERT Seccion (nombre) VALUES 
('Bebidas'),
('Comida'),
('Mercancía');

INSERT Categoria (nombre, id_seccion) VALUES 
('Cafés Calientes', 1),
('Frappuccino', 1),
('Panadería', 2),
('Sándwiches', 2);

INSERT Producto (id_categoria, nombre, descripcion, estado) VALUES 
(1, 'Caffè Latte', 'Espresso con leche vaporizada', 'Activo'),
(2, 'Caramel Frappuccino', 'Café, leche y caramelo', 'Activo'),
(3, 'Butter Croissant', 'Mantequilla francesa', 'Activo'),
(4, 'Ham & Cheese Panini', 'Jamón y queso artesanal', 'Activo');

INSERT Producto_presentacion (id_producto, presentacion, precio, stock) VALUES 
(1, 'Alto', 11.50, 100),
(1, 'Grande', 13.50, 100),
(1, 'Venti', 15.00, 100),
(2, 'Alto', 14.50, 50),
(2, 'Grande', 16.90, 50),
(3, 'Porción', 8.50, 30),
(4, 'Porción', 18.90, 15);

INSERT Documento (tipo) VALUES 
('DNI'),
('C.E.'),
('Pasaporte');

INSERT Usuario (Correo, passwordd, nombres, apellidos, id_documneto, numero_documento, cumpleaños) VALUES 
('admin@starbucks.com', 'star123', 'Juan', 'Pérez', 1, '77889900', '1995-05-20'),
('cliente@gmail.com', 'cafe456', 'Maria', 'García', 2, '00123456', '1990-11-10');


  

