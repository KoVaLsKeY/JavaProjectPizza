CREATE SCHEMA IF NOT EXISTS `pizzeria` DEFAULT CHARACTER SET utf8mb4 ;
USE `pizzeria` ;

CREATE TABLE IF NOT EXISTS `pizzeria`.`user` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
  `first_name` VARCHAR(45) NOT NULL,
  `last_name` VARCHAR(60) NOT NULL,
  `email` VARCHAR(255) NOT NULL,
  `phone_number` VARCHAR(20) NOT NULL,
  `password_hash` VARCHAR(255) NOT NULL,
  `address` VARCHAR(255) NULL,
  `created_at` DATETIME NOT NULL,
  `updated_at` DATETIME NOT NULL,
  `deleted_at` DATETIME NULL,
  `email_verified_at` DATETIME NULL,
  `role` ENUM('CUSTOMER', 'MANAGER', 'COOK', 'COURIER') NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `email_UNIQUE` (`email` ASC) VISIBLE)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`auth_token` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
  `type` ENUM("EMAIL_VERIFICATION", "PASSWORD_RESET") NOT NULL,
  `token` VARCHAR(64) NOT NULL,
  `revoked` TINYINT NOT NULL,
  `user_id` BIGINT(20) NOT NULL,
  `expires_at` DATETIME NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `token_UNIQUE` (`token` ASC) VISIBLE,
  INDEX `fk_password_reset_token_user1_idx` (`user_id` ASC) VISIBLE,
  CONSTRAINT `fk_password_reset_token_user1`
  FOREIGN KEY (`user_id`)
  REFERENCES `pizzeria`.`user` (`id`)
  ON DELETE NO ACTION
  ON UPDATE NO ACTION)
  ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`pizza` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
  `slug` VARCHAR(45) NOT NULL,
  `name` VARCHAR(100) NOT NULL,
  `description` VARCHAR(255) NOT NULL,
  `image_url` VARCHAR(255) NULL,
  `created_at` DATETIME NOT NULL,
  `updated_at` DATETIME NOT NULL,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `slug_UNIQUE` (`slug` ASC) VISIBLE)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`tag` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(45) NOT NULL,
  `created_at` DATETIME NOT NULL,
  `updated_at` DATETIME NOT NULL,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `name_UNIQUE` (`name` ASC) VISIBLE)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`pizza_has_tag` (
  `pizza_id` BIGINT(20) NOT NULL,
  `tag_id` BIGINT(20) NOT NULL,
  PRIMARY KEY (`pizza_id`, `tag_id`),
  INDEX `fk_Pizza_has_Tag_Tag1_idx` (`tag_id` ASC) VISIBLE,
  INDEX `fk_Pizza_has_Tag_Pizza1_idx` (`pizza_id` ASC) VISIBLE,
  CONSTRAINT `fk_pizza_has_tag_pizza1`
    FOREIGN KEY (`pizza_id`)
    REFERENCES `pizzeria`.`pizza` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_pizza_has_tag_tag1`
    FOREIGN KEY (`tag_id`)
    REFERENCES `pizzeria`.`tag` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`ingredient` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(100) NOT NULL,
  `description` VARCHAR(255) NULL,
  `image_url` VARCHAR(255) NULL,
  `editable` TINYINT NOT NULL,
  `price` DECIMAL(10,2) NULL,
  `created_at` DATETIME NOT NULL,
  `updated_at` DATETIME NOT NULL,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`))
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`pizza_has_ingredient` (
  `pizza_id` BIGINT(20) NOT NULL,
  `ingredient_id` BIGINT(20) NOT NULL,
  PRIMARY KEY (`pizza_id`, `ingredient_id`),
  INDEX `fk_Pizza_has_ingredient_ingredient1_idx` (`ingredient_id` ASC) VISIBLE,
  INDEX `fk_Pizza_has_ingredient_Pizza1_idx` (`pizza_id` ASC) VISIBLE,
  CONSTRAINT `fk_pizza_has_ingredient_pizza1`
    FOREIGN KEY (`pizza_id`)
    REFERENCES `pizzeria`.`pizza` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_pizza_has_ingredient_ingredient1`
    FOREIGN KEY (`ingredient_id`)
    REFERENCES `pizzeria`.`ingredient` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`discount` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
  `is_used` TINYINT NOT NULL DEFAULT 0,
  `amount` DECIMAL(10,2) NOT NULL,
  `code` VARCHAR(30) NOT NULL,
  `created_at` DATETIME NOT NULL,
  `valid_to` DATETIME NULL,
  `user_id` BIGINT(20) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `code_UNIQUE` (`code` ASC) VISIBLE,
  INDEX `fk_discount_user1_idx` (`user_id` ASC) VISIBLE,
  CONSTRAINT `fk_discount_user1`
    FOREIGN KEY (`user_id`)
    REFERENCES `pizzeria`.`user` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`user_order` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
  `full_user_name` VARCHAR(110) NOT NULL,
  `user_email` VARCHAR(255) NOT NULL,
  `user_phone` VARCHAR(20) NOT NULL,
  `address` VARCHAR(255) NOT NULL,
  `discount_id` BIGINT(20) NULL,
  `discount` DECIMAL(10,2) NULL,
  `total_price` DECIMAL(10,2) NOT NULL,
  `created_at` DATETIME NOT NULL,
  `customer_id` BIGINT(20) NOT NULL,
  `courier_id` BIGINT(20) NULL,
  `cook_id` BIGINT(20) NULL,
  PRIMARY KEY (`id`),
  INDEX `fk_order_user1_idx` (`customer_id` ASC) VISIBLE,
  INDEX `fk_user_order_discount1_idx` (`discount_id` ASC) VISIBLE,
  INDEX `fk_user_order_user2_idx` (`courier_id` ASC) VISIBLE,
  INDEX `fk_user_order_user3_idx` (`cook_id` ASC) VISIBLE,
  CONSTRAINT `fk_user_order_user1`
    FOREIGN KEY (`customer_id`)
    REFERENCES `pizzeria`.`user` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_user_order_discount1`
    FOREIGN KEY (`discount_id`)
    REFERENCES `pizzeria`.`discount` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_user_order_user2`
    FOREIGN KEY (`courier_id`)
    REFERENCES `pizzeria`.`user` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_user_order_user3`
    FOREIGN KEY (`cook_id`)
    REFERENCES `pizzeria`.`user` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`status` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
  `type` ENUM('NEW', 'COOKING', 'READY', 'DELIVERING', 'DELIVERED') NOT NULL,
  `order_id` BIGINT(20) NOT NULL,
  `created_at` DATETIME NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `fk_state_order1_idx` (`order_id` ASC) INVISIBLE,
  INDEX `index_order_id_created_at` (`order_id` ASC, `created_at` ASC) VISIBLE,
  CONSTRAINT `fk_status_order1`
    FOREIGN KEY (`order_id`)
    REFERENCES `pizzeria`.`user_order` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`cart` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
  `user_id` BIGINT(20) NOT NULL,
  `updated_at` DATETIME NOT NULL,
  `discount_id` BIGINT(20) NULL,
  PRIMARY KEY (`id`),
  INDEX `fk_cart_users1_idx` (`user_id` ASC) VISIBLE,
  UNIQUE INDEX `user_id_UNIQUE` (`user_id` ASC) VISIBLE,
  INDEX `fk_cart_discount1_idx` (`discount_id` ASC) VISIBLE,
  CONSTRAINT `fk_cart_users1`
    FOREIGN KEY (`user_id`)
    REFERENCES `pizzeria`.`user` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_cart_discount1`
    FOREIGN KEY (`discount_id`)
    REFERENCES `pizzeria`.`discount` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`order_item` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(100) NOT NULL,
  `size` VARCHAR(45) NOT NULL,
  `price` DECIMAL(10,2) NOT NULL,
  `order_id` BIGINT(20) NOT NULL,
  `pizza_id` BIGINT(20) NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `fk_order_items_orders1_idx` (`order_id` ASC) VISIBLE,
  INDEX `fk_order_items_pizzas1_idx` (`pizza_id` ASC) VISIBLE,
  CONSTRAINT `fk_order_item_user_order1`
    FOREIGN KEY (`order_id`)
    REFERENCES `pizzeria`.`user_order` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_order_item_pizza1`
    FOREIGN KEY (`pizza_id`)
    REFERENCES `pizzeria`.`pizza` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`order_item_has_ingredient` (
  `order_item_id` BIGINT(20) NOT NULL,
  `ingredient_id` BIGINT(20) NOT NULL,
  `name` VARCHAR(100) NOT NULL,
  `added` TINYINT NOT NULL,
  `price` DECIMAL(10,2) NULL,
  PRIMARY KEY (`order_item_id`, `ingredient_id`),
  INDEX `fk_order_items_has_ingredients_ingredients1_idx` (`ingredient_id` ASC) VISIBLE,
  INDEX `fk_order_items_has_ingredients_order_items1_idx` (`order_item_id` ASC) VISIBLE,
  CONSTRAINT `fk_order_item_has_ingredient_order_item1`
    FOREIGN KEY (`order_item_id`)
    REFERENCES `pizzeria`.`order_item` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_order_item_has_ingredient_ingredient1`
    FOREIGN KEY (`ingredient_id`)
    REFERENCES `pizzeria`.`ingredient` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`size` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(30) NOT NULL,
  `diameter_cm` SMALLINT NOT NULL,
  `created_at` DATETIME NOT NULL,
  `updated_at` DATETIME NOT NULL,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `name_UNIQUE` (`name` ASC) VISIBLE)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`size_price` (
  `pizza_id` BIGINT(20) NOT NULL,
  `size_id` BIGINT(20) NOT NULL,
  `price` DECIMAL(10,2) NOT NULL,
  `created_at` DATETIME NOT NULL,
  `updated_at` DATETIME NOT NULL,
  PRIMARY KEY (`pizza_id`, `size_id`),
  INDEX `fk_pizza_has_size_size1_idx` (`size_id` ASC) VISIBLE,
  INDEX `fk_pizza_has_size_pizza1_idx` (`pizza_id` ASC) VISIBLE,
  CONSTRAINT `fk_pizza_has_size_pizza1`
    FOREIGN KEY (`pizza_id`)
    REFERENCES `pizzeria`.`pizza` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_pizza_has_size_size1`
    FOREIGN KEY (`size_id`)
    REFERENCES `pizzeria`.`size` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`cart_item` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
  `cart_id` BIGINT(20) NOT NULL,
  `pizza_id` BIGINT(20) NOT NULL,
  `size_id` BIGINT(20) NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `fk_cart_items_carts1_idx` (`cart_id` ASC) VISIBLE,
  INDEX `fk_cart_item_size_price1_idx` (`pizza_id` ASC, `size_id` ASC) VISIBLE,
  CONSTRAINT `fk_cart_item_cart1`
    FOREIGN KEY (`cart_id`)
    REFERENCES `pizzeria`.`cart` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_cart_item_size_price1`
    FOREIGN KEY (`pizza_id` , `size_id`)
    REFERENCES `pizzeria`.`size_price` (`pizza_id` , `size_id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pizzeria`.`cart_item_has_ingredient` (
  `cart_item_id` BIGINT(20) NOT NULL,
  `ingredient_id` BIGINT(20) NOT NULL,
  `added` TINYINT NOT NULL,
  PRIMARY KEY (`cart_item_id`, `ingredient_id`),
  INDEX `fk_cart_items_has_ingredients_ingredients1_idx` (`ingredient_id` ASC) VISIBLE,
  INDEX `fk_cart_items_has_ingredients_cart_items1_idx` (`cart_item_id` ASC) VISIBLE,
  CONSTRAINT `fk_cart_item_has_ingredient_cart_item1`
    FOREIGN KEY (`cart_item_id`)
    REFERENCES `pizzeria`.`cart_item` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_cart_item_has_ingredient_ingredient1`
    FOREIGN KEY (`ingredient_id`)
    REFERENCES `pizzeria`.`ingredient` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;