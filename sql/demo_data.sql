USE `pizzeria`;

-- ==========================================================
-- Demo data for Pizzeria (10 pizzas x 3 sizes, 15 ingredients,
-- 5 tags, 2 clients, 2 cooks, 2 couriers, 1 manager, 5 orders,
-- filled cart, discount codes)
-- BCrypt hash below corresponds to password: "password"
-- ==========================================================

-- 1. Users
INSERT INTO `user` (`id`, `first_name`, `last_name`, `email`, `phone_number`, `password_hash`, `address`, `created_at`, `updated_at`, `deleted_at`, `email_verified_at`, `role`) VALUES
(1, 'Martin', 'Novák', 'martin.novak@pizzeria.sk', '+421901111111', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Trieda A. Hlinku 1, 949 01 Nitra', NOW(), NOW(), NULL, NULL, 'CUSTOMER'),
(2, 'Lucia', 'Kováčová', 'lucia.kovacova@pizzeria.sk', '+421902222222', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Štefánikova trieda 15, 949 01 Nitra', NOW(), NOW(), NULL, NOW(), 'CUSTOMER'),
(3, 'Peter', 'Horváth', 'peter.horvath@pizzeria.sk', '+421903333333', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Mostná 12, 949 01 Nitra', NOW(), NOW(), NULL, NOW(), 'COOK'),
(4, 'Jana', 'Vargová', 'jana.vargova@pizzeria.sk', '+421904444444', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Kupecká 8, 949 01 Nitra', NOW(), NOW(), NULL, NOW(), 'COOK'),
(5, 'Tomáš', 'Baláž', 'tomas.balaz@pizzeria.sk', '+421905555555', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Chrenovská 22, 949 01 Nitra', NOW(), NOW(), NULL, NOW(), 'COURIER'),
(6, 'Marek', 'Tóth', 'marek.toth@pizzeria.sk', '+421906666666', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Klokočina 44, 949 11 Nitra', NOW(), NOW(), NULL, NOW(), 'COURIER'),
(7, 'Admin', 'Pizzeria', 'admin@pizzeria.sk', '+421907777777', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Trieda A. Hlinku 1, 949 01 Nitra', NOW(), NOW(), NULL, NOW(), 'MANAGER');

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
(1, 'Paradajkový základ', 'Domáca talianska paradajková omáčka (vegan)', NULL, 0, 0.00, NOW(), NOW(), NULL),
(2, 'Smotanový základ', 'Jemný smotanový základ s cesnakom (vegetarian)', NULL, 0, 0.50, NOW(), NOW(), NULL),
(3, 'Mozzarella', 'Čerstvá talianska mozzarella (vegetarian)', NULL, 1, 1.20, NOW(), NOW(), NULL),
(4, 'Čerstvá bazalka', 'Voňavé lístky čerstvej bazalky (vegan)', NULL, 1, 0.50, NOW(), NOW(), NULL),
(5, 'Pepperoni saláma', 'Pikantná saláma pepperoni', NULL, 1, 1.50, NOW(), NOW(), NULL),
(6, 'Šunka', 'Kvalitná bravčová šunka', NULL, 1, 1.40, NOW(), NOW(), NULL),
(7, 'Šampiňóny', 'Čerstvé krájané šampiňóny (vegan)', NULL, 1, 0.90, NOW(), NOW(), NULL),
(8, 'Gorgonzola', 'Taliansky syr s modrou plesňou (vegetarian)', NULL, 1, 1.50, NOW(), NOW(), NULL),
(9, 'Parmezán', 'Zrejúci taliansky parmezán (vegetarian)', NULL, 1, 1.40, NOW(), NOW(), NULL),
(10, 'Kukurica', 'Sladká kukurica (vegan)', NULL, 1, 0.70, NOW(), NOW(), NULL),
(11, 'Čierne olivy', 'Krájané čierne olivy (vegan)', NULL, 1, 0.80, NOW(), NOW(), NULL),
(12, 'Červená cibuľa', 'Čerstvá červená cibuľa (vegan)', NULL, 1, 0.60, NOW(), NOW(), NULL),
(13, 'Jalapeño papričky', 'Pálivé nakladané jalapeño papričky (vegan)', NULL, 1, 0.90, NOW(), NOW(), NULL),
(14, 'Kuracie mäso', 'Grilované kúsky kuracích pŕs', NULL, 1, 1.60, NOW(), NOW(), NULL),
(15, 'Ananás', 'Sladké kúsky ananásu (vegan)', NULL, 1, 0.80, NOW(), NOW(), NULL);

-- 5. Pizzas
INSERT INTO `pizza` (`id`, `slug`, `name`, `description`, `image_url`, `created_at`, `updated_at`, `deleted_at`) VALUES
(1, 'margherita', 'Margherita', 'Paradajkový základ, mozzarella, čerstvá bazalka.', 'https://images.unsplash.com/photo-1579751626657-72bc17010498?w=600', NOW(), NOW(), NULL),
(2, 'pepperoni', 'Pepperoni', 'Paradajkový základ, mozzarella, pikantná saláma pepperoni.', 'https://images.unsplash.com/photo-1513104890138-7c749659a591?w=600', NOW(), NOW(), NULL),
(3, 'quattro-formaggi', 'Quattro Formaggi', 'Smotanový základ, mozzarella, gorgonzola, parmezán.', 'https://images.unsplash.com/photo-1571407970349-bc81e7e96d47?w=600', NOW(), NOW(), NULL),
(4, 'prosciutto-funghi', 'Prosciutto Funghi', 'Paradajkový základ, mozzarella, šunka, šampiňóny.', 'https://images.unsplash.com/photo-1593560708920-61dd98c46a4e?w=600', NOW(), NOW(), NULL),
(5, 'vegetariana', 'Vegetariana', 'Paradajkový základ, mozzarella, kukurica, čierne olivy, červená cibuľa.', 'https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=600', NOW(), NOW(), NULL),
(6, 'funghi', 'Funghi', 'Paradajkový základ, mozzarella, čerstvé šampiňóny.', 'https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?w=600', NOW(), NOW(), NULL),
(7, 'diavola', 'Diavola', 'Paradajkový základ, mozzarella, pepperoni saláma, jalapeño papričky, červená cibuľa.', 'https://images.unsplash.com/photo-1628840042765-356cda07504e?w=600', NOW(), NOW(), NULL),
(8, 'hawaii', 'Hawaii', 'Paradajkový základ, mozzarella, šunka, ananás.', 'https://images.unsplash.com/photo-1565299585323-38d6b0865b47?w=600', NOW(), NOW(), NULL),
(9, 'smotanova-kuracia', 'Smotanová Kuracia', 'Smotanový základ, mozzarella, kuracie mäso, kukurica.', 'https://images.unsplash.com/photo-1595854341625-f33ee10dbf94?w=600', NOW(), NOW(), NULL),
(10, 'olive-parmesan', 'Olive & Parmigiano', 'Paradajkový základ, mozzarella, parmezán, čierne olivy, čerstvá bazalka.', 'https://images.unsplash.com/photo-1588315029754-2dd089d39a1a?w=600', NOW(), NOW(), NULL);

-- 6. Pizza <-> Tag
INSERT INTO `pizza_has_tag` (`pizza_id`, `tag_id`) VALUES
(1, 1), (1, 2), (1, 4),
(2, 3), (2, 4),
(3, 2), (3, 4),
(4, 1),
(5, 2), (5, 5),
(6, 1), (6, 2),
(7, 3),
(8, 1),
(9, 5), (9, 4),
(10, 2), (10, 5);

-- 7. Pizza <-> Ingredient
INSERT INTO `pizza_has_ingredient` (`pizza_id`, `ingredient_id`) VALUES
(1, 1), (1, 3), (1, 4),
(2, 1), (2, 3), (2, 5),
(3, 2), (3, 3), (3, 8), (3, 9),
(4, 1), (4, 3), (4, 6), (4, 7),
(5, 1), (5, 3), (5, 10), (5, 11), (5, 12),
(6, 1), (6, 3), (6, 7),
(7, 1), (7, 3), (7, 5), (7, 12), (7, 13),
(8, 1), (8, 3), (8, 6), (8, 15),
(9, 2), (9, 3), (9, 10), (9, 14),
(10, 1), (10, 3), (10, 4), (10, 9), (10, 11);

-- 8. Size Prices
INSERT INTO `size_price` (`pizza_id`, `size_id`, `price`, `created_at`, `updated_at`) VALUES
(1, 1, 6.20, NOW(), NOW()), (1, 2, 7.90, NOW(), NOW()), (1, 3, 10.50, NOW(), NOW()),
(2, 1, 7.50, NOW(), NOW()), (2, 2, 9.50, NOW(), NOW()), (2, 3, 12.20, NOW(), NOW()),
(3, 1, 8.20, NOW(), NOW()), (3, 2, 10.20, NOW(), NOW()), (3, 3, 13.00, NOW(), NOW()),
(4, 1, 7.20, NOW(), NOW()), (4, 2, 9.20, NOW(), NOW()), (4, 3, 11.90, NOW(), NOW()),
(5, 1, 6.90, NOW(), NOW()), (5, 2, 8.80, NOW(), NOW()), (5, 3, 11.40, NOW(), NOW()),
(6, 1, 6.60, NOW(), NOW()), (6, 2, 8.50, NOW(), NOW()), (6, 3, 11.00, NOW(), NOW()),
(7, 1, 7.90, NOW(), NOW()), (7, 2, 9.90, NOW(), NOW()), (7, 3, 12.80, NOW(), NOW()),
(8, 1, 7.10, NOW(), NOW()), (8, 2, 9.10, NOW(), NOW()), (8, 3, 11.80, NOW(), NOW()),
(9, 1, 7.80, NOW(), NOW()), (9, 2, 9.80, NOW(), NOW()), (9, 3, 12.50, NOW(), NOW()),
(10, 1, 7.40, NOW(), NOW()), (10, 2, 9.40, NOW(), NOW()), (10, 3, 12.10, NOW(), NOW());

-- 9. Discounts
INSERT INTO `discount` (`id`, `user_id`, `is_used`, `amount`, `code`, `created_at`, `valid_to`) VALUES
(1, 1, 1, 2.00, 'PIZZA2', NOW(), DATE_ADD(NOW(), INTERVAL 30 DAY)),
(2, 1, 0, 1.50, 'NITRA150', NOW(), DATE_ADD(NOW(), INTERVAL 30 DAY)),
(3, 2, 0, 3.00, 'VERNOST3', NOW(), DATE_ADD(NOW(), INTERVAL 60 DAY));

-- 10. Orders
INSERT INTO `user_order` (`id`, `customer_id`, `full_user_name`, `user_email`, `user_phone`, `address`, `discount_id`, `discount`, `total_price`, `created_at`, `cook_id`, `courier_id`) VALUES
(1, 1, 'Martin Novák', 'martin.novak@pizzeria.sk', '+421901111111', 'Trieda A. Hlinku 1, 949 01 Nitra', 1, 2.00, 15.40, NOW() - INTERVAL 5 DAY, 3, 5),
(2, 2, 'Lucia Kováčová', 'lucia.kovacova@pizzeria.sk', '+421902222222', 'Štefánikova trieda 15, 949 01 Nitra', NULL, NULL, 10.20, NOW() - INTERVAL 4 DAY, 4, 6),
(3, 1, 'Martin Novák', 'martin.novak@pizzeria.sk', '+421901111111', 'Trieda A. Hlinku 1, 949 01 Nitra', NULL, NULL, 9.90, NOW() - INTERVAL 3 DAY, 3, NULL),
(4, 2, 'Lucia Kováčová', 'lucia.kovacova@pizzeria.sk', '+421902222222', 'Štefánikova trieda 15, 949 01 Nitra', NULL, NULL, 18.30, NOW() - INTERVAL 2 DAY, 4, NULL),
(5, 1, 'Martin Novák', 'martin.novak@pizzeria.sk', '+421901111111', 'Trieda A. Hlinku 1, 949 01 Nitra', NULL, NULL, 9.80, NOW() - INTERVAL 1 DAY, NULL, NULL);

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
(2, 'Pepperoni', 'Stredná', 9.50, 1, 2),
(3, 'Quattro Formaggi', 'Stredná', 10.20, 2, 3),
(4, 'Diavola', 'Stredná', 9.90, 3, 7),
(5, 'Prosciutto Funghi', 'Stredná', 9.20, 4, 4),
(6, 'Hawaii', 'Stredná', 9.10, 4, 8),
(7, 'Smotanová Kuracia', 'Stredná', 9.80, 5, 9);

-- 13. Order item ingredient snapshots
INSERT INTO `order_item_has_ingredient` (`order_item_id`, `ingredient_id`, `name`, `added`, `price`) VALUES
(1, 1, 'Paradajkový základ', 1, 0.00),
(1, 3, 'Mozzarella', 1, 1.20),
(1, 4, 'Čerstvá bazalka', 1, 0.50),
(2, 1, 'Paradajkový základ', 1, 0.00),
(2, 3, 'Mozzarella', 1, 1.20),
(2, 5, 'Pepperoni saláma', 1, 1.50),
(3, 2, 'Smotanový základ', 1, 0.50),
(3, 3, 'Mozzarella', 1, 1.20),
(3, 8, 'Gorgonzola', 1, 1.50),
(3, 9, 'Parmezán', 1, 1.40);

-- 14. Filled cart for client 1
INSERT INTO `cart` (`id`, `user_id`, `updated_at`, `discount_id`) VALUES
(1, 1, NOW(), 2);

INSERT INTO `cart_item` (`id`, `cart_id`, `pizza_id`, `size_id`) VALUES
(1, 1, 1, 2),
(2, 1, 2, 3);

INSERT INTO `cart_item_has_ingredient` (`cart_item_id`, `ingredient_id`, `added`) VALUES
(1, 7, 1),
(2, 13, 1);
