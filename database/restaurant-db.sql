USE restaurant_db;

CREATE TABLE customers (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) NOT NULL UNIQUE,
    email VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE staff (
    staff_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    role VARCHAR(20) NOT NULL
);

CREATE TABLE menu_items (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(20) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    is_available BOOLEAN DEFAULT TRUE
);

CREATE TABLE orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    table_number INT NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

CREATE TABLE order_items (
    order_item_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    item_id INT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (item_id) REFERENCES menu_items(item_id)
);

USE restaurant_db;

INSERT INTO customers (name, phone, email) VALUES
('Rahul Sharma', '9876543210', 'rahul.sharma@email.com'),
('Priya Patel', '9123456789', 'priya.patel@email.com'),
('Arjun Mehta', '9988776655', 'arjun.mehta@email.com');

INSERT INTO staff (name, phone, role) VALUES
('Ramesh Kumar', '9001122334', 'CHEF'),
('Sunita Rao', '9445566778', 'WAITER');

INSERT INTO menu_items (name, category, price, is_available) VALUES
('Butter Chicken', 'FOOD', 320.00, TRUE),
('Paneer Tikka', 'FOOD', 280.00, TRUE),
('Dal Makhani', 'FOOD', 220.00, TRUE),
('Garlic Naan', 'FOOD', 60.00, TRUE),
('Mango Lassi', 'BEVERAGE', 99.00, TRUE),
('Masala Chai', 'BEVERAGE', 49.00, TRUE);


USE restaurant_db;

SELECT * FROM customers;
SELECT * FROM staff;
SELECT * FROM menu_items;