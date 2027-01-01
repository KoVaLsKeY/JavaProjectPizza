SET NAMES utf8mb4;
USE `pizzeria`;

-- ==========================================================
-- Demo data for Pizzeria (10 pizzas x 3 sizes, 26 ingredients,
-- 5 tags, 2 clients, 2 cooks, 2 couriers, 1 manager, 5 orders,
-- filled cart, discount codes)
-- BCrypt hash below corresponds to password: "password"
-- ==========================================================

-- 1. Users
INSERT INTO `user` (`id`, `first_name`, `last_name`, `email`, `phone_number`, `password_hash`, `address`, `created_at`, `updated_at`, `deleted_at`, `email_verified_at`, `role`) VALUES
(1, 'Martin', 'Novák', 'martin.novak@pizzeria.sk', '+421901111111', '$2a$10$rDnMsNJg7CBORIeKEadWk.wap6jBYWKv8XKJQYVACsFmWX7ZlB.Ci', 'Trieda A. Hlinku 1, 949 01 Nitra', NOW(), NOW(), NULL, NULL, 'CUSTOMER'),
(2, 'Lucia', 'Kováčová', 'lucia.kovacova@pizzeria.sk', '+421902222222', '$2a$10$rDnMsNJg7CBORIeKEadWk.wap6jBYWKv8XKJQYVACsFmWX7ZlB.Ci', 'Štefánikova trieda 15, 949 01 Nitra', NOW(), NOW(), NULL, NOW(), 'CUSTOMER'),
(3, 'Peter', 'Horváth', 'peter.horvath@pizzeria.sk', '+421903333333', '$2a$10$rDnMsNJg7CBORIeKEadWk.wap6jBYWKv8XKJQYVACsFmWX7ZlB.Ci', 'Mostná 12, 949 01 Nitra', NOW(), NOW(), NULL, NOW(), 'COOK'),
(4, 'Jana', 'Vargová', 'jana.vargova@pizzeria.sk', '+421904444444', '$2a$10$rDnMsNJg7CBORIeKEadWk.wap6jBYWKv8XKJQYVACsFmWX7ZlB.Ci', 'Kupecká 8, 949 01 Nitra', NOW(), NOW(), NULL, NOW(), 'COOK'),
(5, 'Tomáš', 'Baláž', 'tomas.balaz@pizzeria.sk', '+421905555555', '$2a$10$rDnMsNJg7CBORIeKEadWk.wap6jBYWKv8XKJQYVACsFmWX7ZlB.Ci', 'Chrenovská 22, 949 01 Nitra', NOW(), NOW(), NULL, NOW(), 'COURIER'),
(6, 'Marek', 'Tóth', 'marek.toth@pizzeria.sk', '+421906666666', '$2a$10$rDnMsNJg7CBORIeKEadWk.wap6jBYWKv8XKJQYVACsFmWX7ZlB.Ci', 'Klokočina 44, 949 11 Nitra', NOW(), NOW(), NULL, NOW(), 'COURIER'),
(7, 'Admin', 'Pizzeria', 'admin@pizzeria.sk', '+421907777777', '$2a$10$rDnMsNJg7CBORIeKEadWk.wap6jBYWKv8XKJQYVACsFmWX7ZlB.Ci', 'Trieda A. Hlinku 1, 949 01 Nitra', NOW(), NOW(), NULL, NOW(), 'MANAGER');

-- 2. Sizes
INSERT INTO `size`
(`id`, `name`, `diameter_cm`, `created_at`, `updated_at`, `deleted_at`) VALUES
(1, 'Malá', 25, NOW(), NOW(), NULL),
(2, 'Stredná', 32, NOW(), NOW(), NULL),
(3, 'Veľká', 40, NOW(), NOW(), NULL);

-- 3. Tags
INSERT INTO `tag` (`id`, `name`, `created_at`, `updated_at`, `deleted_at`) VALUES
(1, 'Klasická', NOW(), NOW(), NULL),
(2, 'Vegetariánska', NOW(), NOW(), NULL),
(3, 'Pikantná', NOW(), NOW(), NULL),
(4, 'Bestseller', NOW(), NOW(), NULL),
(5, 'Novinka', NOW(), NOW(), NULL);

-- 4. Ingredients
INSERT INTO `ingredient` (`id`, `name`, `description`, `image_url`, `editable`, `price`, `created_at`, `updated_at`, `deleted_at`) VALUES
(1, 'Paradajkový základ', 'Domáca talianska paradajková omáčka (vegan)', '/images/ingredients/paradajkovy-zaklad.webp', 0, 0.00, NOW(), NOW(), NULL),
(2, 'Smotanový základ', 'Jemný smotanový základ s cesnakom (vegetarian)', '/images/ingredients/smotanovy-zaklad.webp', 0, 0.50, NOW(), NOW(), NULL),
(3, 'Syr', 'Strúhaný syr na pizzu (vegetarian)', '/images/ingredients/syr.webp', 1, 1.00, NOW(), NOW(), NULL),
(4, 'Mozzarella', 'Čerstvá talianska mozzarella (vegetarian)', '/images/ingredients/mozzarella.webp', 1, 1.20, NOW(), NOW(), NULL),
(5, 'Niva', 'Syr s modrou plesňou (vegetarian)', '/images/ingredients/niva.webp', 1, 1.50, NOW(), NOW(), NULL),
(6, 'Parmezán', 'Zrejúci taliansky parmezán', '/images/ingredients/parmezan.webp', 1, 1.40, NOW(), NOW(), NULL),
(7, 'Bryndza', 'Slovenská bryndza (vegetarian)', '/images/ingredients/bryndza.webp', 1, 1.30, NOW(), NOW(), NULL),
(8, 'Prosciutto', 'Tenké plátky sušenej talianskej šunky', '/images/ingredients/prosciutto.webp', 1, 1.80, NOW(), NOW(), NULL),
(9, 'Šunka', 'Kvalitná bravčová šunka', '/images/ingredients/sunka.webp', 1, 1.40, NOW(), NOW(), NULL),
(10, 'Saláma', 'Krájaná saláma', '/images/ingredients/salama.webp', 1, 1.50, NOW(), NOW(), NULL),
(11, 'Slanina', 'Chrumkavá slanina', '/images/ingredients/slanina.webp', 1, 1.40, NOW(), NOW(), NULL),
(12, 'Klobása', 'Krájaná klobása', '/images/ingredients/klobasa.webp', 1, 1.40, NOW(), NOW(), NULL),
(13, 'Vajce', 'Čerstvé vajce (vegetarian)', '/images/ingredients/vajce.webp', 1, 0.80, NOW(), NOW(), NULL),
(14, 'Morské plody', 'Zmes morských plodov', '/images/ingredients/morske-plody.webp', 1, 2.20, NOW(), NOW(), NULL),
(15, 'Šampiňóny', 'Čerstvé krájané šampiňóny (vegan)', '/images/ingredients/sampinony.webp', 1, 0.90, NOW(), NOW(), NULL),
(16, 'Kukurica', 'Sladká kukurica (vegan)', '/images/ingredients/kukurica.webp', 1, 0.70, NOW(), NOW(), NULL),
(17, 'Čierne olivy', 'Krájané čierne olivy (vegan)', '/images/ingredients/cierne-olivy.webp', 1, 0.80, NOW(), NOW(), NULL),
(18, 'Čerstvá paradajka', 'Plátky čerstvej paradajky (vegan)', '/images/ingredients/paradajka.webp', 1, 0.70, NOW(), NOW(), NULL),
(19, 'Brokolica', 'Ružičky brokolice (vegan)', '/images/ingredients/brokolica.webp', 1, 0.80, NOW(), NOW(), NULL),
(20, 'Chilli papričky', 'Pálivé chilli papričky (vegan)', '/images/ingredients/chilli-papricky.webp', 1, 0.90, NOW(), NOW(), NULL),
(21, 'Červená fazuľa', 'Varená červená fazuľa (vegan)', '/images/ingredients/cervena-fazula.webp', 1, 0.70, NOW(), NOW(), NULL),
(22, 'Ananás', 'Sladké kúsky ananásu (vegan)', '/images/ingredients/ananas.webp', 1, 0.80, NOW(), NOW(), NULL),
(23, 'Rukola', 'Čerstvá rukola (vegan)', '/images/ingredients/rukola.webp', 1, 0.80, NOW(), NOW(), NULL),
(24, 'Cibuľa', 'Čerstvá krájaná cibuľa (vegan)', '/images/ingredients/cibula.webp', 1, 0.60, NOW(), NOW(), NULL),
(25, 'Cesnak', 'Čerstvý cesnak (vegan)', '/images/ingredients/cesnak.webp', 1, 0.40, NOW(), NOW(), NULL),
(26, 'Oregano', 'Sušené oregano (vegan)', '/images/ingredients/oregano.webp', 1, 0.20, NOW(), NOW(), NULL);

-- 5. Pizzas
INSERT INTO `pizza` (`id`, `slug`, `name`, `description`, `image_url`, `created_at`, `updated_at`, `deleted_at`) VALUES
(1, 'margherita', 'Margherita', 'Paradajkový základ, syr, oregano.', '/images/pizzas/margherita.webp', NOW(), NOW(), NULL),
(2, 'bianco', 'Bianco', 'Smotanový základ, mozzarella, prosciutto, niva, oregano.', '/images/pizzas/bianco.webp', NOW(), NOW(), NULL),
(3, 'vegetariana', 'Vegetariana', 'Paradajkový základ, syr, šampiňóny, kukurica, čierne olivy, čerstvá paradajka, brokolica, oregano.', '/images/pizzas/vegetariana.webp', NOW(), NOW(), NULL),
(4, 'mexicana', 'Mexicana', 'Paradajkový základ, syr, slanina, klobása, chilli papričky, kukurica, čierne olivy, červená fazuľa, oregano.', '/images/pizzas/mexicana.webp', NOW(), NOW(), NULL),
(5, 'di-mare', 'Di Mare', 'Paradajkový základ, syr, morské plody, čierne olivy, oregano.', '/images/pizzas/di-mare.webp', NOW(), NOW(), NULL),
(6, 'quattro-formaggi', 'Quattro Formaggi', 'Paradajkový základ, syr, mozzarella, niva, parmezán, oregano.', '/images/pizzas/quattro-formaggi.webp', NOW(), NOW(), NULL),
(7, 'o-sole-mio', 'O Sole Mio', 'Paradajkový základ, syr, šunka, saláma, slanina, vajce, oregano.', '/images/pizzas/o-sole-mio.webp', NOW(), NOW(), NULL),
(8, 'di-parma', 'Di Parma', 'Paradajkový základ, syr, prosciutto, čerstvá paradajka, mozzarella, rukola, oregano.', '/images/pizzas/di-parma.webp', NOW(), NOW(), NULL),
(9, 'hawaii', 'Hawaii', 'Paradajkový základ, syr, šunka, ananás, oregano.', '/images/pizzas/hawaii.webp', NOW(), NOW(), NULL),
(10, 'gazdovska', 'Gazdovská', 'Paradajkový základ, syr, šunka, slanina, šampiňóny, cibuľa, bryndza, cesnak, oregano.', '/images/pizzas/gazdovska.webp', NOW(), NOW(), NULL);

-- 6. Pizza <-> Tag
INSERT INTO `pizza_has_tag` (`pizza_id`, `tag_id`) VALUES
(1, 1), (1, 2), (1, 4),
(2, 5),
(3, 2),
(4, 3), (4, 4),
(5, 5),
(6, 1), (6, 4),
(7, 1),
(8, 4),
(9, 1),
(10, 5);

-- 7. Pizza <-> Ingredient
INSERT INTO `pizza_has_ingredient` (`pizza_id`, `ingredient_id`) VALUES
(1, 1), (1, 3), (1, 26),
(2, 2), (2, 4), (2, 5), (2, 8), (2, 26),
(3, 1), (3, 3), (3, 15), (3, 16), (3, 17), (3, 18), (3, 19), (3, 26),
(4, 1), (4, 3), (4, 11), (4, 12), (4, 16), (4, 17), (4, 20), (4, 21), (4, 26),
(5, 1), (5, 3), (5, 14), (5, 17), (5, 26),
(6, 1), (6, 3), (6, 4), (6, 5), (6, 6), (6, 26),
(7, 1), (7, 3), (7, 9), (7, 10), (7, 11), (7, 13), (7, 26),
(8, 1), (8, 3), (8, 4), (8, 8), (8, 18), (8, 23), (8, 26),
(9, 1), (9, 3), (9, 9), (9, 22), (9, 26),
(10, 1), (10, 3), (10, 7), (10, 9), (10, 11), (10, 15), (10, 24), (10, 25), (10, 26);

-- 8. Size Prices
INSERT INTO `size_price` (`pizza_id`, `size_id`, `price`, `created_at`, `updated_at`) VALUES
(1, 1, 6.20, NOW(), NOW()), (1, 2, 7.90, NOW(), NOW()), (1, 3, 10.50, NOW(), NOW()),
(2, 1, 7.80, NOW(), NOW()), (2, 2, 9.80, NOW(), NOW()), (2, 3, 12.50, NOW(), NOW()),
(3, 1, 6.90, NOW(), NOW()), (3, 2, 8.80, NOW(), NOW()), (3, 3, 11.40, NOW(), NOW()),
(4, 1, 7.90, NOW(), NOW()), (4, 2, 9.90, NOW(), NOW()), (4, 3, 12.80, NOW(), NOW()),
(5, 1, 8.50, NOW(), NOW()), (5, 2, 10.70, NOW(), NOW()), (5, 3, 13.60, NOW(), NOW()),
(6, 1, 8.20, NOW(), NOW()), (6, 2, 10.20, NOW(), NOW()), (6, 3, 13.00, NOW(), NOW()),
(7, 1, 7.60, NOW(), NOW()), (7, 2, 9.70, NOW(), NOW()), (7, 3, 12.50, NOW(), NOW()),
(8, 1, 8.40, NOW(), NOW()), (8, 2, 10.60, NOW(), NOW()), (8, 3, 13.50, NOW(), NOW()),
(9, 1, 7.10, NOW(), NOW()), (9, 2, 9.10, NOW(), NOW()), (9, 3, 11.80, NOW(), NOW()),
(10, 1, 8.00, NOW(), NOW()), (10, 2, 10.10, NOW(), NOW()), (10, 3, 13.00, NOW(), NOW());

-- 9. Discounts
INSERT INTO `discount` (`id`, `user_id`, `is_used`, `amount`, `code`, `created_at`, `valid_to`) VALUES
(1, 1, 1, 2.00, 'PIZZA2', NOW(), DATE_ADD(NOW(), INTERVAL 30 DAY)),
(2, 1, 0, 1.50, 'NITRA150', NOW(), DATE_ADD(NOW(), INTERVAL 30 DAY)),
(3, 2, 0, 3.00, 'VERNOST3', NOW(), DATE_ADD(NOW(), INTERVAL 60 DAY));

-- 10. Orders
INSERT INTO `user_order` (`id`, `customer_id`, `full_user_name`, `user_email`, `user_phone`, `address`, `discount_id`, `discount`, `total_price`, `created_at`, `cook_id`, `courier_id`) VALUES
(1, 1, 'Martin Novák', 'martin.novak@pizzeria.sk', '+421901111111', 'Trieda A. Hlinku 1, 949 01 Nitra', 1, 2.00, 15.70, NOW() - INTERVAL 5 DAY, 3, 5),
(2, 2, 'Lucia Kováčová', 'lucia.kovacova@pizzeria.sk', '+421902222222', 'Štefánikova trieda 15, 949 01 Nitra', NULL, NULL, 10.20, NOW() - INTERVAL 4 DAY, 4, 6),
(3, 1, 'Martin Novák', 'martin.novak@pizzeria.sk', '+421901111111', 'Trieda A. Hlinku 1, 949 01 Nitra', NULL, NULL, 9.90, NOW() - INTERVAL 3 DAY, 3, NULL),
(4, 2, 'Lucia Kováčová', 'lucia.kovacova@pizzeria.sk', '+421902222222', 'Štefánikova trieda 15, 949 01 Nitra', NULL, NULL, 18.80, NOW() - INTERVAL 2 DAY, 4, NULL),
(5, 1, 'Martin Novák', 'martin.novak@pizzeria.sk', '+421901111111', 'Trieda A. Hlinku 1, 949 01 Nitra', NULL, NULL, 10.60, NOW() - INTERVAL 1 DAY, NULL, NULL);

-- 11. Order status history
INSERT INTO `status` (`type`, `order_id`, `created_at`) VALUES
('NEW', 1, NOW() - INTERVAL 5 DAY),
('COOKING', 1, NOW() - INTERVAL 5 DAY + INTERVAL 10 MINUTE),
('READY', 1, NOW() - INTERVAL 5 DAY + INTERVAL 25 MINUTE),
('DELIVERING', 1, NOW() - INTERVAL 5 DAY + INTERVAL 30 MINUTE),
('DELIVERED', 1, NOW() - INTERVAL 5 DAY + INTERVAL 60 MINUTE),
('NEW', 2, NOW() - INTERVAL 4 DAY),
('COOKING', 2, NOW() - INTERVAL 4 DAY + INTERVAL 10 MINUTE),
('READY', 2, NOW() - INTERVAL 4 DAY + INTERVAL 25 MINUTE),
('DELIVERING', 2, NOW() - INTERVAL 4 DAY + INTERVAL 30 MINUTE),
('NEW', 3, NOW() - INTERVAL 3 DAY),
('COOKING', 3, NOW() - INTERVAL 3 DAY + INTERVAL 10 MINUTE),
('READY', 3, NOW() - INTERVAL 3 DAY + INTERVAL 25 MINUTE),
('NEW', 4, NOW() - INTERVAL 2 DAY),
('COOKING', 4, NOW() - INTERVAL 2 DAY + INTERVAL 10 MINUTE),
('NEW', 5, NOW() - INTERVAL 1 DAY);

-- 12. Order items (snapshots)
INSERT INTO `order_item` (`id`, `name`, `size`, `price`, `order_id`, `pizza_id`) VALUES
(1, 'Margherita', 'Stredná', 7.90, 1, 1),
(2, 'Bianco', 'Stredná', 9.80, 1, 2),
(3, 'Quattro Formaggi', 'Stredná', 10.20, 2, 6),
(4, 'Mexicana', 'Stredná', 9.90, 3, 4),
(5, 'O Sole Mio', 'Stredná', 9.70, 4, 7),
(6, 'Hawaii', 'Stredná', 9.10, 4, 9),
(7, 'Di Parma', 'Stredná', 10.60, 5, 8);

-- 13. Order item ingredient snapshots
INSERT INTO `order_item_has_ingredient` (`order_item_id`, `ingredient_id`, `name`, `added`, `price`) VALUES
(1, 1, 'Paradajkový základ', 1, 0.00),
(1, 3, 'Syr', 1, 1.00),
(1, 26, 'Oregano', 1, 0.20),
(2, 2, 'Smotanový základ', 1, 0.50),
(2, 4, 'Mozzarella', 1, 1.20),
(2, 5, 'Niva', 1, 1.50),
(2, 8, 'Prosciutto', 1, 1.80),
(2, 26, 'Oregano', 1, 0.20),
(3, 1, 'Paradajkový základ', 1, 0.00),
(3, 3, 'Syr', 1, 1.00),
(3, 4, 'Mozzarella', 1, 1.20),
(3, 5, 'Niva', 1, 1.50),
(3, 6, 'Parmezán', 1, 1.40),
(3, 26, 'Oregano', 1, 0.20),
(4, 1, 'Paradajkový základ', 1, 0.00),
(4, 3, 'Syr', 1, 1.00),
(4, 11, 'Slanina', 1, 1.40),
(4, 12, 'Klobása', 1, 1.40),
(4, 16, 'Kukurica', 1, 0.70),
(4, 17, 'Čierne olivy', 1, 0.80),
(4, 20, 'Chilli papričky', 1, 0.90),
(4, 21, 'Červená fazuľa', 1, 0.70),
(4, 26, 'Oregano', 1, 0.20),
(5, 1, 'Paradajkový základ', 1, 0.00),
(5, 3, 'Syr', 1, 1.00),
(5, 9, 'Šunka', 1, 1.40),
(5, 10, 'Saláma', 1, 1.50),
(5, 11, 'Slanina', 1, 1.40),
(5, 13, 'Vajce', 1, 0.80),
(5, 26, 'Oregano', 1, 0.20),
(6, 1, 'Paradajkový základ', 1, 0.00),
(6, 3, 'Syr', 1, 1.00),
(6, 9, 'Šunka', 1, 1.40),
(6, 22, 'Ananás', 1, 0.80),
(6, 26, 'Oregano', 1, 0.20),
(7, 1, 'Paradajkový základ', 1, 0.00),
(7, 3, 'Syr', 1, 1.00),
(7, 4, 'Mozzarella', 1, 1.20),
(7, 8, 'Prosciutto', 1, 1.80),
(7, 18, 'Čerstvá paradajka', 1, 0.70),
(7, 23, 'Rukola', 1, 0.80),
(7, 26, 'Oregano', 1, 0.20);

-- 14. Filled cart for client 1
INSERT INTO `cart` (`id`, `user_id`, `updated_at`, `discount_id`) VALUES
(1, 1, NOW(), 2);

INSERT INTO `cart_item` (`id`, `cart_id`, `pizza_id`, `size_id`) VALUES
(1, 1, 1, 2), -- Margherita, Stredná
(2, 1, 7, 3); -- O Sole Mio, Veľká

INSERT INTO `cart_item_has_ingredient` (`cart_item_id`, `ingredient_id`, `added`) VALUES
(1, 15, 1), -- + Šampiňóny
(2, 20, 1); -- + Chilli papričky
