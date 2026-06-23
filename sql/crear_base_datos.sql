
DROP DATABASE IF EXISTS practica;
CREATE DATABASE practica DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE practica;
CREATE TABLE suculenta (
    id_suculenta BIGINT NOT NULL AUTO_INCREMENT,
    nombre_comun VARCHAR(100) NOT NULL,
    nombre_cientifico VARCHAR(120) NOT NULL,
    familia VARCHAR(80) NOT NULL,
    color_principal VARCHAR(50) NOT NULL,
    altura_cm INT,
    precio_estimado DECIMAL(10,2),
    nivel_riego VARCHAR(50) NOT NULL,
    ruta_imagen VARCHAR(800) NOT NULL,
    PRIMARY KEY (id_suculenta)
);
INSERT INTO suculenta (nombre_comun,nombre_cientifico,familia,color_principal,altura_cm,precio_estimado,nivel_riego,ruta_imagen) VALUES
('Echeveria elegans','Echeveria elegans','Crassulaceae','Verde azulado',12,3500.00,'Bajo','https://images.unsplash.com/photo-1459411552884-841db9b3cc2a'),
('Aloe vera','Aloe barbadensis miller','Asphodelaceae','Verde',40,4500.00,'Moderado','https://images.unsplash.com/photo-1596547609652-9cf5d8c09d1d'),
('Sedum burrito','Sedum morganianum','Crassulaceae','Verde claro',25,5000.00,'Bajo','https://images.unsplash.com/photo-1509423350716-97f9360b4e09'),
('Haworthia zebra','Haworthiopsis attenuata','Asphodelaceae','Verde con blanco',10,3000.00,'Bajo','https://images.unsplash.com/photo-1485955900006-10f4d324d411'),
('Kalanchoe tomentosa','Kalanchoe tomentosa','Crassulaceae','Gris verdoso',30,4200.00,'Moderado','https://images.unsplash.com/photo-1463320726281-696a485928c7');
DROP USER IF EXISTS 'usuario_practica'@'localhost';
CREATE USER 'usuario_practica'@'localhost' IDENTIFIED BY 'la_Clave';
GRANT ALL PRIVILEGES ON practica.* TO 'usuario_practica'@'localhost';
FLUSH PRIVILEGES;
