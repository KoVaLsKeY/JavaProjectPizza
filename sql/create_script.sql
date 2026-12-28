CREATE DATABASE IF NOT EXISTS `pizzeria`
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE `pizzeria`;

-- 1. user (таблицю role прибрано, роль винесено в ENUM; 1 роль -> N користувачів)
CREATE TABLE `user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `first_name` VARCHAR(45) NOT NULL,
  `last_name` VARCHAR(60) NOT NULL,
  `email` VARCHAR(255) NOT NULL,
  `phone_number` VARCHAR(20) NOT NULL,
  `password_hash` VARCHAR(255) NOT NULL,
  `address` VARCHAR(255) NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` DATETIME NULL,
  `role` ENUM('user', 'courier', 'cook', 'admin') NOT NULL DEFAULT 'user',
  PRIMARY KEY (`id`),
  INDEX `idx_user_role` (`role`)
) ENGINE=InnoDB;

-- 2. discount (зв'язок user -> discount змінено на 1:N, без UNIQUE на user_id)
CREATE TABLE `discount` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `user_id` BIGINT NOT NULL,
  `is_used` TINYINT NOT NULL DEFAULT 0,
  `amount` DECIMAL(10,2) NOT NULL,
  `code` VARCHAR(30) NOT NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `valid_to` DATETIME NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `idx_discount_user_id` (`user_id`),
  CONSTRAINT `fk_discount_user`
    FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
    ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB;

-- 3. user_order (user 1:N user_order; discount 0..1:1 user_order)
CREATE TABLE `user_order` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `customer_id` BIGINT NOT NULL,
  `full_user_name` VARCHAR(110) NOT NULL,
  `user_email` VARCHAR(255) NOT NULL,
  `user_phone` VARCHAR(20) NOT NULL,
  `address` VARCHAR(255) NOT NULL,
  `discount_id` BIGINT NULL,
  `discount` DECIMAL(10,2) NULL,
  `total_price` DECIMAL(10,2) NOT NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  INDEX `idx_user_order_customer_id` (`customer_id`),
  UNIQUE INDEX `uq_user_order_discount_id` (`discount_id`),
  CONSTRAINT `fk_user_order_customer`
    FOREIGN KEY (`customer_id`) REFERENCES `user` (`id`)
    ON DELETE NO ACTION ON UPDATE NO ACTION,
  CONSTRAINT `fk_user_order_discount`
    FOREIGN KEY (`discount_id`) REFERENCES `discount` (`id`)
    ON DELETE SET NULL ON UPDATE NO ACTION
) ENGINE=InnoDB;

-- 4. status (видалено set_by; user_order 1:N status)
CREATE TABLE `status` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `type` ENUM('NEW', 'CONFIRMED', 'COOKING', 'READY', 'DELIVERING', 'DELIVERED', 'CANCELLED') NOT NULL,
  `order_id` BIGINT NOT NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  INDEX `idx_status_order_id` (`order_id`),
  CONSTRAINT `fk_status_order`
    FOREIGN KEY (`order_id`) REFERENCES `user_order` (`id`)
    ON DELETE CASCADE ON UPDATE NO ACTION
) ENGINE=InnoDB;

-- 5. assigned_to (додано cook_id NOT NULL та courier_id NULL; обидва -> user.id)
CREATE TABLE `assigned_to` (
  `order_id` BIGINT NOT NULL,
  `cook_id` BIGINT NOT NULL,
  `courier_id` BIGINT NULL,
  PRIMARY KEY (`order_id`),
  INDEX `idx_assigned_to_cook_id` (`cook_id`),
  INDEX `idx_assigned_to_courier_id` (`courier_id`),
  CONSTRAINT `fk_assigned_to_order`
    FOREIGN KEY (`order_id`) REFERENCES `user_order` (`id`)
    ON DELETE CASCADE ON UPDATE NO ACTION,
  CONSTRAINT `fk_assigned_to_cook`
    FOREIGN KEY (`cook_id`) REFERENCES `user` (`id`)
    ON DELETE NO ACTION ON UPDATE NO ACTION,
  CONSTRAINT `fk_assigned_to_courier`
    FOREIGN KEY (`courier_id`) REFERENCES `user` (`id`)
    ON DELETE SET NULL ON UPDATE NO ACTION
) ENGINE=InnoDB;

-- 6. cart (user 1:1 cart; discount 0..1:1 cart)
CREATE TABLE `cart` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `user_id` BIGINT NOT NULL,
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `discount_id` BIGINT NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `uq_cart_user_id` (`user_id`),
  UNIQUE INDEX `uq_cart_discount_id` (`discount_id`),
  CONSTRAINT `fk_cart_user`
    FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
    ON DELETE CASCADE ON UPDATE NO ACTION,
  CONSTRAINT `fk_cart_discount`
    FOREIGN KEY (`discount_id`) REFERENCES `discount` (`id`)
    ON DELETE SET NULL ON UPDATE NO ACTION
) ENGINE=InnoDB;

-- 7. pizza
CREATE TABLE `pizza` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `slug` VARCHAR(45) NOT NULL,
  `name` VARCHAR(100) NOT NULL,
  `description` VARCHAR(255) NOT NULL,
  `image_url` VARCHAR(255) NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB;

-- 8. tag
CREATE TABLE `tag` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(45) NOT NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB;

-- 9. pizza_has_tag (M:N)
CREATE TABLE `pizza_has_tag` (
  `pizza_id` BIGINT NOT NULL,
  `tag_id` BIGINT NOT NULL,
  PRIMARY KEY (`pizza_id`, `tag_id`),
  INDEX `idx_pizza_has_tag_tag_id` (`tag_id`),
  CONSTRAINT `fk_pizza_has_tag_pizza`
    FOREIGN KEY (`pizza_id`) REFERENCES `pizza` (`id`)
    ON DELETE CASCADE ON UPDATE NO ACTION,
  CONSTRAINT `fk_pizza_has_tag_tag`
    FOREIGN KEY (`tag_id`) REFERENCES `tag` (`id`)
    ON DELETE CASCADE ON UPDATE NO ACTION
) ENGINE=InnoDB;

-- 10. ingredient
CREATE TABLE `ingredient` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(100) NOT NULL,
  `description` VARCHAR(255) NULL,
  `image_url` VARCHAR(255) NULL,
  `editable` TINYINT NOT NULL,
  `price` DECIMAL(10,2) NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB;

-- 11. pizza_has_ingredient (M:N)
CREATE TABLE `pizza_has_ingredient` (
  `pizza_id` BIGINT NOT NULL,
  `ingredient_id` BIGINT NOT NULL,
  PRIMARY KEY (`pizza_id`, `ingredient_id`),
  INDEX `idx_pizza_has_ingredient_ingredient_id` (`ingredient_id`),
  CONSTRAINT `fk_pizza_has_ingredient_pizza`
    FOREIGN KEY (`pizza_id`) REFERENCES `pizza` (`id`)
    ON DELETE CASCADE ON UPDATE NO ACTION,
  CONSTRAINT `fk_pizza_has_ingredient_ingredient`
    FOREIGN KEY (`ingredient_id`) REFERENCES `ingredient` (`id`)
    ON DELETE CASCADE ON UPDATE NO ACTION
) ENGINE=InnoDB;

-- 12. size
CREATE TABLE `size` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(30) NOT NULL,
  `diameter_cm` SMALLINT NOT NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB;

-- 13. size_price (M:N між pizza і size із ціною)
CREATE TABLE `size_price` (
  `pizza_id` BIGINT NOT NULL,
  `size_id` BIGINT NOT NULL,
  `price` DECIMAL(10,2) NOT NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`pizza_id`, `size_id`),
  INDEX `idx_size_price_size_id` (`size_id`),
  CONSTRAINT `fk_size_price_pizza`
    FOREIGN KEY (`pizza_id`) REFERENCES `pizza` (`id`)
    ON DELETE CASCADE ON UPDATE NO ACTION,
  CONSTRAINT `fk_size_price_size`
    FOREIGN KEY (`size_id`) REFERENCES `size` (`id`)
    ON DELETE CASCADE ON UPDATE NO ACTION
) ENGINE=InnoDB;

-- 14. order_item (user_order 1:N order_item; pizza 1:N order_item)
CREATE TABLE `order_item` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(100) NOT NULL,
  `size` VARCHAR(45) NOT NULL,
  `price` DECIMAL(10,2) NOT NULL,
  `order_id` BIGINT NOT NULL,
  `pizza_id` BIGINT NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `idx_order_item_order_id` (`order_id`),
  INDEX `idx_order_item_pizza_id` (`pizza_id`),
  CONSTRAINT `fk_order_item_order`
    FOREIGN KEY (`order_id`) REFERENCES `user_order` (`id`)
    ON DELETE CASCADE ON UPDATE NO ACTION,
  CONSTRAINT `fk_order_item_pizza`
    FOREIGN KEY (`pizza_id`) REFERENCES `pizza` (`id`)
    ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB;

-- 15. order_item_has_ingredient (M:N)
CREATE TABLE `order_item_has_ingredient` (
  `order_item_id` BIGINT NOT NULL,
  `ingredient_id` BIGINT NOT NULL,
  `name` VARCHAR(100) NOT NULL,
  `added` TINYINT NOT NULL,
  `price` DECIMAL(10,2) NULL,
  PRIMARY KEY (`order_item_id`, `ingredient_id`),
  INDEX `idx_order_item_has_ingredient_ingredient_id` (`ingredient_id`),
  CONSTRAINT `fk_order_item_has_ingredient_order_item`
    FOREIGN KEY (`order_item_id`) REFERENCES `order_item` (`id`)
    ON DELETE CASCADE ON UPDATE NO ACTION,
  CONSTRAINT `fk_order_item_has_ingredient_ingredient`
    FOREIGN KEY (`ingredient_id`) REFERENCES `ingredient` (`id`)
    ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB;

-- 16. cart_item (cart 1:N cart_item; складений FK на size_price(pizza_id, size_id))
CREATE TABLE `cart_item` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `cart_id` BIGINT NOT NULL,
  `pizza_id` BIGINT NOT NULL,
  `size_id` BIGINT NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `idx_cart_item_cart_id` (`cart_id`),
  INDEX `idx_cart_item_size_price` (`pizza_id`, `size_id`),
  CONSTRAINT `fk_cart_item_cart`
    FOREIGN KEY (`cart_id`) REFERENCES `cart` (`id`)
    ON DELETE CASCADE ON UPDATE NO ACTION,
  CONSTRAINT `fk_cart_item_size_price`
    FOREIGN KEY (`pizza_id`, `size_id`) REFERENCES `size_price` (`pizza_id`, `size_id`)
    ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB;

-- 17. cart_item_has_ingredient (M:N)
CREATE TABLE `cart_item_has_ingredient` (
  `cart_item_id` BIGINT NOT NULL,
  `ingredient_id` BIGINT NOT NULL,
  `added` TINYINT NOT NULL,
  PRIMARY KEY (`cart_item_id`, `ingredient_id`),
  INDEX `idx_cart_item_has_ingredient_ingredient_id` (`ingredient_id`),
  CONSTRAINT `fk_cart_item_has_ingredient_cart_item`
    FOREIGN KEY (`cart_item_id`) REFERENCES `cart_item` (`id`)
    ON DELETE CASCADE ON UPDATE NO ACTION,
  CONSTRAINT `fk_cart_item_has_ingredient_ingredient`
    FOREIGN KEY (`ingredient_id`) REFERENCES `ingredient` (`id`)
    ON DELETE CASCADE ON UPDATE NO ACTION
) ENGINE=InnoDB;
