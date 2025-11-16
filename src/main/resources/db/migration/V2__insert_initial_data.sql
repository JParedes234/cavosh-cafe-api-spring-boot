-- =============================================
-- V2__insert_initial_data.sql
-- Datos iniciales para senati_vi_nrc_40629_cavosh_v2
-- =============================================

-- 1. MONEDAS
INSERT IGNORE INTO currencies (id, name, symbol) VALUES
('USD', 'US Dollar', '$'),
('EUR', 'Euro', '€'),
('PLN', 'Polish Zloty', 'zł'),
('PEN', 'Peruvian Sol', 'S/');

-- 2. PAÍSES
INSERT IGNORE INTO countries (id, name, phone_code) VALUES
('PE', 'Perú', '+51'),
('PL', 'Polonia', '+48'),
('US', 'Estados Unidos', '+1');

-- 3. ESTADOS / REGIONES
INSERT IGNORE INTO states (country_id, name, code) VALUES
('PE', 'Lima', 'LIM'),
('PE', 'Arequipa', 'ARE'),
('PL', 'Mazowieckie', 'MZ'),
('US', 'California', 'CA');

-- 4. CIUDADES
INSERT IGNORE INTO cities (state_id, name) VALUES
((SELECT id FROM states WHERE code = 'LIM' LIMIT 1), 'Lima'),
((SELECT id FROM states WHERE code = 'LIM' LIMIT 1), 'Miraflores'),
((SELECT id FROM states WHERE code = 'LIM' LIMIT 1), 'San Isidro'),
((SELECT id FROM states WHERE code = 'ARE' LIMIT 1), 'Arequipa'),
((SELECT id FROM states WHERE code = 'MZ' LIMIT 1), 'Warsaw'),
((SELECT id FROM states WHERE code = 'CA' LIMIT 1), 'Los Angeles');

-- 5. TIENDAS
INSERT IGNORE INTO stores (city_id, name, address, latitude, longitude, phone, opens_at, closes_at) VALUES
(
  (SELECT id FROM cities WHERE name = 'Miraflores' LIMIT 1),
  'Cavosh Miraflores',
  'Av. Larco 123, Miraflores, Lima',
  -12.121500,
  -77.029700,
  '+51 987 654 321',
  '08:00:00',
  '22:00:00'
),
(
  (SELECT id FROM cities WHERE name = 'San Isidro' LIMIT 1),
  'Cavosh San Isidro',
  'Calle Los Pinos 456, San Isidro, Lima',
  -12.097800,
  -77.035200,
  '+51 987 654 322',
  '09:00:00',
  '23:00:00'
),
(
  (SELECT id FROM cities WHERE name = 'Warsaw' LIMIT 1),
  'Cavosh Warsaw',
  'ul. Marszałkowska 1, Warsaw',
  52.229700,
  21.012200,
  '+48 22 123 4567',
  '10:00:00',
  '00:00:00'
);

-- 6. CATEGORÍAS
INSERT IGNORE INTO categories (name, description, image_url, sort_order) VALUES
('Pizzas', 'Pizzas artesanales con masa madre', 'https://example.com/pizza.jpg', 1),
('Bebidas', 'Refrescos, jugos y más', 'https://example.com/drinks.jpg', 2),
('Postres', 'Dulces para el final', 'https://example.com/dessert.jpg', 3),
('Entradas', 'Para empezar bien', 'https://example.com/starters.jpg', 4);

-- 7. PRODUCTOS
INSERT IGNORE INTO products (category_id, name, description, base_price, image_url) VALUES
(
  (SELECT id FROM categories WHERE name = 'Pizzas' LIMIT 1),
  'Pizza Margherita',
  'Tomate, mozzarella, albahaca',
  35.00,
  'https://example.com/margherita.jpg'
),
(
  (SELECT id FROM categories WHERE name = 'Pizzas' LIMIT 1),
  'Pizza Pepperoni',
  'Pepperoni, mozzarella, salsa',
  42.00,
  'https://example.com/pepperoni.jpg'
),
(
  (SELECT id FROM categories WHERE name = 'Bebidas' LIMIT 1),
  'Coca Cola 500ml',
  'Refresco clásico',
  6.00,
  'https://example.com/coke.jpg'
),
(
  (SELECT id FROM categories WHERE name = 'Bebidas' LIMIT 1),
  'Agua Mineral',
  'Sin gas, 600ml',
  4.00,
  'https://example.com/water.jpg'
),
(
  (SELECT id FROM categories WHERE name = 'Postres' LIMIT 1),
  'Tiramisú',
  'Café, mascarpone, cacao',
  18.00,
  'https://example.com/tiramisu.jpg'
);

-- 8. VARIANTES
INSERT IGNORE INTO product_variants (product_id, name, sku, additional_price) VALUES
(
  (SELECT id FROM products WHERE name = 'Pizza Margherita' LIMIT 1),
  'Pequeña (25cm)',
  'PIZ-MAR-S',
  0.00
),
(
  (SELECT id FROM products WHERE name = 'Pizza Margherita' LIMIT 1),
  'Mediana (30cm)',
  'PIZ-MAR-M',
  10.00
),
(
  (SELECT id FROM products WHERE name = 'Pizza Margherita' LIMIT 1),
  'Grande (35cm)',
  'PIZ-MAR-L',
  20.00
);

-- 9. ADDONS
INSERT IGNORE INTO addons (name, is_required, min_selections, max_selections) VALUES
('Tamaño', TRUE, 1, 1),
('Borde', FALSE, 0, 1),
('Salsas Extra', FALSE, 0, 3);

-- 10. OPCIONES DE ADDONS
INSERT IGNORE INTO addon_options (addon_id, name, price) VALUES
(
  (SELECT id FROM addons WHERE name = 'Tamaño' LIMIT 1),
  'Pequeña',
  0.00
),
(
  (SELECT id FROM addons WHERE name = 'Tamaño' LIMIT 1),
  'Mediana',
  10.00
),
(
  (SELECT id FROM addons WHERE name = 'Tamaño' LIMIT 1),
  'Grande',
  20.00
),
(
  (SELECT id FROM addons WHERE name = 'Borde' LIMIT 1),
  'Queso',
  8.00
),
(
  (SELECT id FROM addons WHERE name = 'Borde' LIMIT 1),
  'Ajo',
  5.00
),
(
  (SELECT id FROM addons WHERE name = 'Salsas Extra' LIMIT 1),
  'Ranch',
  3.00
),
(
  (SELECT id FROM addons WHERE name = 'Salsas Extra' LIMIT 1),
  'BBQ',
  3.00
);

-- 11. ASIGNAR ADDONS A PRODUCTOS
INSERT IGNORE INTO product_addons (product_id, addon_id) VALUES
(
  (SELECT id FROM products WHERE name = 'Pizza Margherita' LIMIT 1),
  (SELECT id FROM addons WHERE name = 'Tamaño' LIMIT 1)
),
(
  (SELECT id FROM products WHERE name = 'Pizza Margherita' LIMIT 1),
  (SELECT id FROM addons WHERE name = 'Borde' LIMIT 1)
),
(
  (SELECT id FROM products WHERE name = 'Pizza Margherita' LIMIT 1),
  (SELECT id FROM addons WHERE name = 'Salsas Extra' LIMIT 1)
),
(
  (SELECT id FROM products WHERE name = 'Pizza Pepperoni' LIMIT 1),
  (SELECT id FROM addons WHERE name = 'Tamaño' LIMIT 1)
),
(
  (SELECT id FROM products WHERE name = 'Pizza Pepperoni' LIMIT 1),
  (SELECT id FROM addons WHERE name = 'Borde' LIMIT 1)
);

-- 12. MÉTODOS DE ENTREGA
INSERT IGNORE INTO delivery_methods (id, name) VALUES
(1, 'Recoger en tienda'),
(2, 'Delivery');

-- 13. ESTADOS DE PEDIDO
INSERT IGNORE INTO order_statuses (id, code, name, description) VALUES
(1, 'PENDING', 'Pendiente', 'Esperando confirmación'),
(2, 'CONFIRMED', 'Confirmado', 'Aceptado por la tienda'),
(3, 'PREPARING', 'En preparación', 'Cocinando'),
(4, 'READY', 'Listo', 'Listo para recoger/entregar'),
(5, 'DELIVERED', 'Entregado', 'Entregado al cliente'),
(6, 'CANCELLED', 'Cancelado', 'Cancelado');

-- 14. PROVEEDORES DE PAGO
INSERT IGNORE INTO payment_providers (id, name, code, website) VALUES
(1, 'Stripe', 'stripe', 'https://stripe.com'),
(2, 'PayPal', 'paypal', 'https://paypal.com'),
(3, 'Mercado Pago', 'mercadopago', 'https://mercadopago.com');

-- 15. TIPOS DE PAGO
INSERT IGNORE INTO payment_method_types (id, name, code) VALUES
(1, 'Tarjeta', 'card'),
(2, 'Efectivo', 'cash'),
(3, 'PayPal', 'paypal'),
(4, 'Apple Pay', 'apple_pay'),
(5, 'Transferencia', 'transfer');

-- 16. USUARIO DE PRUEBA
INSERT IGNORE INTO people (full_name) VALUES ('Admin Cavosh');

INSERT IGNORE INTO users (person_id, email, password, is_active)
SELECT 
  (SELECT id FROM people WHERE full_name = 'Admin Cavosh' LIMIT 1),
  'admin@cavosh.com',
  'admin123',
  TRUE
WHERE NOT EXISTS (SELECT 1 FROM users WHERE email = 'admin@cavosh.com');

INSERT IGNORE INTO user_preferences (user_id, receive_notifications, share_location_data, student_discount, currency_code)
SELECT 
  (SELECT id FROM users WHERE email = 'admin@cavosh.com' LIMIT 1),
  TRUE, TRUE, FALSE, 'PEN'
WHERE EXISTS (SELECT 1 FROM users WHERE email = 'admin@cavosh.com');