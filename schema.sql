CREATE DATABASE IF NOT EXISTS rubik_shop;
USE rubik_shop;

DROP TABLE IF EXISTS products;
CREATE TABLE products (
    id int primary key auto_increment,
    name varchar(100) not null,
    category varchar(50) not null,
    brand varchar(30) not null,
    price int not null check (price > 0),
    sku varchar(50) not null unique,
    stock int not null default 0 check (stock >= 0),
    created_at timestamp not null default current_timestamp,
    updated_at timestamp not null default current_timestamp on update CURRENT_TIMESTAMP
);

INSERT INTO products (name, category, brand, price, sku, stock)
VALUES ('Moyu RS3M 3x3 Magnetic', '3x3', 'Moyu', 250000, 'MOYU-RS3M-MAG', 9),
       ('Moyu RS3M 3x3 Non-Magnetic', '3x3', 'Moyu', 180000, 'MOYU-RS3M-NON', 15),
       ('GAN V100 Maglev UV', '3x3', 'GAN', 920000, 'GAN-V100-UV', 7),
       ('GAN V100 Maglev Frosted', '3x3', 'GAN', 855000, 'GAN-V100-FRO', 5),
       ('GAN Megaminx Maglev UV', 'Megaminx', 'GAN', 1725000, 'GAN-MGM-UV', 13),
       ('QiYi Wingy Skewb Magnetic', 'Skewb', 'QiYi', 375000, 'QIYI-SKEWB-MAG', 1),
       ('YJ MGC 4x4 Stickerless Magnetic', '4x4', 'YongJun', 551000, 'YJ-MGC-4X4-MAG', 12),
       ('ShengShou Square-1 Magnetic', 'Square-1', 'ShengShou', 320000, 'SS-SQUARE1-MAG', 10),
       ('QiYi Clock Magnetic', 'Clock', 'QiYi', 450000, 'QIYI-CLOCK-MAG', 0),
       ('YuXin Little Magic Pyraminx Magnetic', 'Pyraminx', 'YuXin', 190000, 'YX-PYRA-MAG', 12);