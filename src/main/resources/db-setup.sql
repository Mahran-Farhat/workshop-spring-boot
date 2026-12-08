CREATE DATABASE IF NOT EXISTS workshop
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

-- Recommended workshop user. Run these commands as a MySQL administrator.
CREATE USER IF NOT EXISTS 'library_user'@'localhost' IDENTIFIED BY 'library_password';
GRANT ALL PRIVILEGES ON workshop.* TO 'library_user'@'localhost';
FLUSH PRIVILEGES;
