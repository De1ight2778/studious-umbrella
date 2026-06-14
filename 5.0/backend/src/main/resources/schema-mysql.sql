CREATE DATABASE IF NOT EXISTS drone_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE drone_db;

CREATE TABLE IF NOT EXISTS sys_user (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    username    VARCHAR(64)  NOT NULL UNIQUE,
    password    VARCHAR(128) NOT NULL,
    salt        VARCHAR(64)  NOT NULL,
    nickname    VARCHAR(64),
    status      INT          DEFAULT 1,
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS drone_info (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    name            VARCHAR(128) NOT NULL,
    serial_number   VARCHAR(64)  NOT NULL UNIQUE,
    model           VARCHAR(64),
    manufacturer    VARCHAR(128),
    max_flight_time INT,
    max_range_km    DECIMAL(10, 2),
    max_altitude_m  INT,
    weight_kg       DECIMAL(10, 2),
    camera_spec     VARCHAR(256),
    battery_type    VARCHAR(64),
    status          VARCHAR(32)  DEFAULT 'ACTIVE',
    ai_generated    TINYINT      DEFAULT 0,
    remark          VARCHAR(512),
    create_time     DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_time     DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
