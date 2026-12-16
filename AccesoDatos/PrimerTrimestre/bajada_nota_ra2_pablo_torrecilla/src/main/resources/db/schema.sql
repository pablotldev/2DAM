-- Examen de recuperación RA2 · Acceso a Datos (0486)
-- Ejecutar como root en la consola de MySQL de la máquina virtual ANTES del examen.
-- La tabla cargadores NO se crea aquí: la tiene que crear el programa del alumno (tarea 1).

CREATE DATABASE IF NOT EXISTS recarga_db;
GRANT ALL PRIVILEGES ON recarga_db.* TO 'alumno'@'%';
FLUSH PRIVILEGES;

USE recarga_db;

DROP PROCEDURE IF EXISTS sp_registrar_revision;

DELIMITER //
-- Tras la revisión, el cargador queda OPERATIVO con la potencia medida por el técnico.
CREATE PROCEDURE sp_registrar_revision(IN p_codigo VARCHAR(20), IN p_potencia_kw INT)
BEGIN
    UPDATE cargadores
       SET potencia_kw = p_potencia_kw,
           estado = 'OPERATIVO'
     WHERE codigo = p_codigo;
END //
DELIMITER ;

-- Para dejar la BD limpia entre un alumno y otro (o al terminar):
-- DROP TABLE IF EXISTS recarga_db.cargadores;


