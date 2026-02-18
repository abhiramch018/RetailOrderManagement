USE retail_order_db;

INSERT INTO categories (name, description, is_active, created_at, updated_at)
VALUES
('Furniture', 'Home and office furniture', TRUE, NOW(), NOW()),
('Stationery', 'Office supplies', TRUE, NOW(), NOW());

INSERT INTO products (product_code, name, description, unit_price, stock_quantity, category_id, brand, is_active, created_at, updated_at)
VALUES
('PRD-801', 'Office Chair', 'Ergonomic chair', 4500.00, 25, 1, 'Godrej', TRUE, NOW(), NOW()),
('PRD-802', 'Writing Notebook', 'A4 size notebook', 120.00, 200, 2, 'Classmate', TRUE, NOW(), NOW());

INSERT INTO customers (customer_code, first_name, last_name, email, phone, city, state, pincode, is_active, created_at, updated_at)
VALUES
('CUST-801', 'Arjun', 'Reddy', 'arjun.reddy@email.com', '9000000001', 'Bangalore', 'Karnataka', '560001', TRUE, NOW(), NOW());
