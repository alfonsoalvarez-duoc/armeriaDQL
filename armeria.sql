DROP DATABASE IF EXISTS armeria;
CREATE DATABASE armeria;
USE armeria;

CREATE TABLE ventas (
                        id           INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                        tipo         VARCHAR(10)  NOT NULL,
                        codigo       VARCHAR(20)  NOT NULL,
                        nombre       VARCHAR(100) NOT NULL,
                        precio_base  INT          NOT NULL,
                        cantidad     INT          NOT NULL,
                        estado       VARCHAR(20)  NOT NULL,
                        automatica   BOOLEAN,
                        calibre_alto BOOLEAN,
                        blindaje     BOOLEAN,
                        nivel2       BOOLEAN
);

SELECT * FROM ventas;