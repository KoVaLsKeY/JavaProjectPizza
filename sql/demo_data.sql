USE `pizzeria`;

-- ==========================================================
-- Demo data for Pizzeria (10 pizzas x 3 sizes, 15 ingredients,
-- 5 tags, 2 clients, 2 cooks, 2 couriers, 1 admin, 5 orders,
-- filled cart, discount codes)
-- BCrypt hash below corresponds to password: "password"
-- ==========================================================

-- 1. Users
INSERT INTO `user` (`id`, `first_name`, `last_name`, `email`, `phone_number`, `password_hash`, `address`, `role`) VALUES
(1, 'Martin', 'Novák', 'martin.novak@pizzeria.sk', '+421901111111', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Trieda A. Hlinku 1, 949 01 Nitra', 'CUSTOMER'),
(2, 'Lucia', 'Kováčová', 'lucia.kovacova@pizzeria.sk', '+421902222222', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Štefánikova trieda 15, 949 01 Nitra', 'CUSTOMER'),
(3, 'Peter', 'Horváth', 'peter.horvath@pizzeria.sk', '+421903333333', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Mostná 12, 949 01 Nitra', 'COOK'),
(4, 'Jana', 'Vargová', 'jana.vargova@pizzeria.sk', '+421904444444', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Kupecká 8, 949 01 Nitra', 'COOK'),
(5, 'Tomáš', 'Baláž', 'tomas.balaz@pizzeria.sk', '+421905555555', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Chrenovská 22, 949 01 Nitra', 'COURIER'),
(6, 'Marek', 'Tóth', 'marek.toth@pizzeria.sk', '+421906666666', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Klokočina 44, 949 11 Nitra', 'COURIER'),
(7, 'Admin', 'Pizzeria', 'admin@pizzeria.sk', '+421907777777', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Trieda A. Hlinku 1, 949 01 Nitra', 'COOK');

-- 2. Sizes (3 sizes)
INSERT INTO `size` (`id`, `name`, `diameter_cm`) VALUES
(1, 'Malá', 25),
(2, 'Stredná', 32),
(3, 'Veľká', 40);

-- 3. Tags (5 tags)
INSERT INTO `tag` (`id`, `name`) VALUES
(1, 'Klasická'),
(2, 'Vegetariánska'),
(3, 'Pikantná'),
(4, 'Bestseller'),
(5, 'Novinka');

-- 4. Ingredients (15 ingredients: tomato/smotana base, vegan, vegetarian, meats)
INSERT INTO `ingredient` (`id`, `name`, `description`, `image_url`, `editable`, `price`) VALUES
(1, 'Paradajkový základ', 'Domáca talianska paradajková omáčka (vegan)', NULL, 0, 0.00),
(2, 'Smotanový základ', 'Jemný smotanový základ s cesnakom (vegetarian)', NULL, 0, 0.50),
(3, 'Mozzarella', 'Čerstvá talianska mozzarella (vegetarian)', NULL, 1, 1.20),
(4, 'Čerstvá bazalka', 'Voňavé lístky čerstvej bazalky (vegan)', NULL, 1, 0.50),
(5, 'Pepperoni saláma', 'Pikantná saláma pepperoni', NULL, 1, 1.50),
(6, 'Šunka', 'Kvalitná bravčová šunka', NULL, 1, 1.40),
(7, 'Šampiňóny', 'Čerstvé krájané šampiňóny (vegan)', NULL, 1, 0.90),
(8, 'Gorgonzola', 'Taliansky syr s modrou plesňou (vegetarian)', NULL, 1, 1.50),
(9, 'Parmezán', 'Zrejúci taliansky parmezán (vegetarian)', NULL, 1, 1.40),
(10, 'Kukurica', 'Sladká kukurica (vegan)', NULL, 1, 0.70),
(11, 'Čierne olivy', 'Krájané čierne olivy (vegan)', NULL, 1, 0.80),
(12, 'Červená cibuľa', 'Čerstvá červená cibuľa (vegan)', NULL, 1, 0.60),
(13, 'Jalapeño papričky', 'Pálivé nakladané jalapeño papričky (vegan)', NULL, 1, 0.90),
(14, 'Kuracie mäso', 'Grilované kúsky kuracích pŕs', NULL, 1, 1.60),
(15, 'Ananás', 'Sladké kúsky ananásu (vegan)', NULL, 1, 0.80);

-- 5. Pizzas (10 pizzas with unique slugs)
INSERT INTO `pizza` (`id`, `slug`, `name`, `description`, `image_url`) VALUES
(1, 'margherita', 'Margherita', 'Paradajkový základ, mozzarella, čerstvá bazalka.', 'https://images.unsplash.com/photo-1579751626657-72bc17010498?w=600'),
(2, 'pepperoni', 'Pepperoni', 'Paradajkový základ, mozzarella, pikantná saláma pepperoni.', 'https://images.unsplash.com/photo-1513104890138-7c749659a591?w=600'),
(3, 'quattro-formaggi', 'Quattro Formaggi', 'Smotanový základ, mozzarella, gorgonzola, parmezán.', 'https://images.unsplash.com/photo-1571407970349-bc81e7e96d47?w=600'),
(4, 'prosciutto-funghi', 'Prosciutto Funghi', 'Paradajkový základ, mozzarella, šunka, šampiňóny.', 'https://images.unsplash.com/photo-1593560708920-61dd98c46a4e?w=600'),
(5, 'vegetariana', 'Vegetariana', 'Paradajkový základ, mozzarella, kukurica, čierne olivy, červená cibuľa.', 'https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=600'),
(6, 'funghi', 'Funghi', 'Paradajkový základ, mozzarella, čerstvé šampiňóny.', 'https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?w=600'),
(7, 'diavola', 'Diavola', 'Paradajkový základ, mozzarella, pepperoni saláma, jalapeño papričky, červená cibuľa.', 'https://images.unsplash.com/photo-1628840042765-356cda07504e?w=600'),
(8, 'hawaii', 'Hawaii', 'Paradajkový základ, mozzarella, šunka, ananás.', 'https://images.unsplash.com/photo-1565299585323-38d6b0865b47?w=600'),
(9, 'smotanova-kuracia', 'Smotanová Kuracia', 'Smotanový základ, mozzarella, kuracie mäso, kukurica.', 'https://images.unsplash.com/photo-1595854341625-f33ee10dbf94?w=600'),
(10, 'olive-parmesan', 'Olive & Parmigiano', 'Paradajkový základ, mozzarella, parmezán, čierne olivy, čerstvá bazalka.', 'https://images.unsplash.com/photo-1588315029754-2dd089d39a1a?w=600');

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

-- 8. Size Prices (10 pizzas x 3 sizes = 30 rows)
INSERT INTO `size_price` (`pizza_id`, `size_id`, `price`) VALUES
(1, 1, 6.20), (1, 2, 7.90), (1, 3, 10.50),
(2, 1, 7.50), (2, 2, 9.50), (2, 3, 12.20),
(3, 1, 8.20), (3, 2, 10.20), (3, 3, 13.00),
(4, 1, 7.20), (4, 2, 9.20), (4, 3, 11.90),
(5, 1, 6.90), (5, 2, 8.80), (5, 3, 11.40),
(6, 1, 6.60), (6, 2, 8.50), (6, 3, 11.00),
(7, 1, 7.90), (7, 2, 9.90), (7, 3, 12.80),
(8, 1, 7.10), (8, 2, 9.10), (8, 3, 11.80),
(9, 1, 7.80), (9, 2, 9.80), (9, 3, 12.50),
(10, 1, 7.40), (10, 2, 9.40), (10, 3, 12.10);

-- 9. Discounts
INSERT INTO `discount` (`id`, `user_id`, `is_used`, `amount`, `code`, `valid_to`) VALUES
(1, 1, 1, 2.00, 'PIZZA2', DATE_ADD(NOW(), INTERVAL 30 DAY)),
(2, 1, 0, 1.50, 'NITRA150', DATE_ADD(NOW(), INTERVAL 30 DAY)),
(3, 2, 0, 3.00, 'VERNOST3', DATE_ADD(NOW(), INTERVAL 60 DAY));

-- 10. Orders (5 orders in different statuses)
INSERT INTO `user_order` (`id`, `customer_id`, `full_user_name`, `user_email`, `user_phone`, `address`, `discount_id`, `discount`, `total_price`) VALUES
(1, 1, 'Martin Novák', 'martin.novak@pizzeria.sk', '+421901111111', 'Trieda A. Hlinku 1, 949 01 Nitra', 1, 2.00, 15.40),
(2, 2, 'Lucia Kováčová', 'lucia.kovacova@pizzeria.sk', '+421902222222', 'Štefánikova trieda 15, 949 01 Nitra', NULL, NULL, 10.20),
(3, 1, 'Martin Novák', 'martin.novak@pizzeria.sk', '+421901111111', 'Trieda A. Hlinku 1, 949 01 Nitra', NULL, NULL, 9.90),
(4, 2, 'Lucia Kováčová', 'lucia.kovacova@pizzeria.sk', '+421902222222', 'Štefánikova trieda 15, 949 01 Nitra', NULL, NULL, 18.30),
(5, 1, 'Martin Novák', 'martin.novak@pizzeria.sk', '+421901111111', 'Trieda A. Hlinku 1, 949 01 Nitra', NULL, NULL, 9.80);

-- 11. Order status history
INSERT INTO `status` (`type`, `order_id`) VALUES
('NEW', 1), ('COOKING', 1), ('READY', 1), ('DELIVERING', 1), ('DELIVERED', 1),
('NEW', 2), ('COOKING', 2), ('READY', 2), ('DELIVERING', 2),
('NEW', 3), ('COOKING', 3), ('READY', 3),
('NEW', 4), ('COOKING', 4),
('NEW', 5);

-- 12. Assigned staff
INSERT INTO `assigned_to` (`order_id`, `cook_id`, `courier_id`) VALUES
(1, 3, 5),
(2, 4, 6),
(3, 3, NULL),
(4, 4, NULL);

-- 13. Order items (snapshots)
INSERT INTO `order_item` (`id`, `name`, `size`, `price`, `order_id`, `pizza_id`) VALUES
(1, 'Margherita', 'Stredná', 7.90, 1, 1),
(2, 'Pepperoni', 'Stredná', 9.50, 1, 2),
(3, 'Quattro Formaggi', 'Stredná', 10.20, 2, 3),
(4, 'Diavola', 'Stredná', 9.90, 3, 7),
(5, 'Prosciutto Funghi', 'Stredná', 9.20, 4, 4),
(6, 'Hawaii', 'Stredná', 9.10, 4, 8),
(7, 'Smotanová Kuracia', 'Stredná', 9.80, 5, 9);

-- 14. Order item ingredient snapshots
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

-- 15. Filled cart for client 1
INSERT INTO `cart` (`id`, `user_id`, `discount_id`) VALUES
(1, 1, 2);

INSERT INTO `cart_item` (`id`, `cart_id`, `pizza_id`, `size_id`) VALUES
(1, 1, 1, 2),
(2, 1, 2, 3);

INSERT INTO `cart_item_has_ingredient` (`cart_item_id`, `ingredient_id`, `added`) VALUES
(1, 7, 1),
(2, 13, 1);
