/*
Team - 4
Database Testing 
*/

use opencart;

select * from oc_product;
select quantity from oc_product where product_id = 30;
select model from oc_product where product_id = 30;
select * from oc_product_description;
SELECT p.product_id, pd.name, p.price, p.status 
FROM oc_product p
JOIN oc_product_description pd ON p.product_id = pd.product_id
WHERE pd.name = 'tessst';



SELECT product_id, model, price FROM oc_product WHERE price < 0;   /*BUG -> price can be less than 0*/
SELECT * FROM oc_product WHERE price IS NULL OR price = 0; /*BUG -> price can be 0 or null*/
SELECT product_id, model, quantity FROM oc_product WHERE quantity < 0; /*BUG -> quantity can be less than 0*/


-- إضافة 5 منتجات اختبارية (مصحح)
INSERT INTO `oc_product` (
    `model`, `sku`, `upc`, `ean`, `jan`, `isbn`, `mpn`,
    `location`, `quantity`, `stock_status_id`, `image`,
    `manufacturer_id`, `shipping`, `price`, `points`,
    `tax_class_id`, `date_available`, `weight`, `weight_class_id`,
    `length`, `width`, `height`, `length_class_id`,
    `subtract`, `minimum`, `sort_order`, `status`,
    `date_added`, `date_modified`
) VALUES
-- المنتج 1
('MODEL001', 'SKU001', 'UPC001', 'EAN001', 'JAN001', 'ISBN001', 'MPN001',
 'Location1', 100, 7, 'catalog/demo/iphone_1.jpg',
 0, 1, 299.99, 0, 9, '2024-01-01', 1.00, 1,
 10.00, 5.00, 2.00, 1,
 1, 1, 1, 1,
 NOW(), NOW()),

-- المنتج 2  
('MODEL002', 'SKU002', 'UPC002', 'EAN002', 'JAN002', 'ISBN002', 'MPN002',
 'Location2', 50, 7, 'catalog/demo/macbook_1.jpg',
 0, 1, 1299.99, 0, 9, '2024-01-01', 2.50, 1,
 30.00, 25.00, 5.00, 1,
 1, 1, 2, 1,
 NOW(), NOW()),

-- المنتج 3
('MODEL003', 'SKU003', 'UPC003', 'EAN003', 'JAN003', 'ISBN003', 'MPN003',
 'Location3', 200, 7, 'catalog/demo/canon_eos_5d_1.jpg',
 0, 1, 599.99, 0, 9, '2024-01-01', 1.20, 1,
 15.00, 10.00, 8.00, 1,
 1, 1, 3, 1,
 NOW(), NOW()),

-- المنتج 4
('MODEL004', 'SKU004', 'UPC004', 'EAN004', 'JAN004', 'ISBN004', 'MPN004',
 'Location4', 75, 7, 'catalog/demo/htc_touch_hd_1.jpg',
 0, 1, 199.99, 0, 9, '2024-01-01', 0.50, 1,
 12.00, 6.00, 1.00, 1,
 1, 1, 4, 1,
 NOW(), NOW()),

-- المنتج 5
('MODEL005', 'SKU005', 'UPC005', 'EAN005', 'JAN005', 'ISBN005', 'MPN005',
 'Location5', 150, 7, 'catalog/demo/palm_treo_pro_1.jpg',
 0, 1, 399.99, 0, 9, '2024-01-01', 0.80, 1,
 11.00, 5.50, 1.50, 1,
 1, 1, 5, 1,
 NOW(), NOW());


select * from oc_user;
select * from oc_user_login;
select * from oc_address;

select * from oc_customer;
select firstname,email,password from oc_customer where firstname = '@#$@#@';
SELECT * FROM oc_customer WHERE email IS NULL;
SELECT email FROM oc_customer GROUP BY email HAVING COUNT(*) > 1;



select * from oc_category_description;
select category_id,name,description from oc_category_description where name = 'test';

select * from oc_cart;

select * from oc_order;
SELECT * FROM oc_order WHERE total IS NULL;

select * from oc_order_product;
select * from oc_return;
select * from oc_coupon;
select * from oc_coupon_product;
select * from oc_coupon_history;

SELECT order_id FROM oc_order WHERE customer_id NOT IN (SELECT customer_id FROM oc_customer);

SELECT order_id, customer_id FROM oc_order WHERE order_id IN (1,2,6,7);

SELECT email, COUNT(*) FROM oc_customer GROUP BY email HAVING COUNT(*) > 1;

SELECT customer_id FROM oc_customer WHERE firstname = '' OR email = '';

SELECT password FROM oc_customer WHERE password NOT LIKE '$%$%';

 SELECT * FROM oc_product WHERE product_id = 1 OR 1=1; /*sql injection -> all products apper !!*/
SELECT * FROM oc_product WHERE model = 'test' UNION SELECT 1,2,3,4,5;



 
