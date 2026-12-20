CREATE DATABASE sakhi_db;
USE sakhi_db;

SHOW DATABASES;
SELECT DATABASE();

ALTER USER 'root'@'localhost'
IDENTIFIED BY 'your_actual_mysql_password';

USE sakhi_db;
SHOW TABLES;

SELECT
    id,
    reference_number,
    title,
    category,
    status,
    attachment_name,
    attachment_path,
    created_at
FROM complaints
ORDER BY id DESC;

FLUSH PRIVILEGES;
