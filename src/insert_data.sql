USE CLOTHES_STORE;

INSERT INTO User (username, password, fullname, email, phone, address, role, status, createdAt) VALUES
('customer1', 'pass123', 'Nguyễn Văn A', 'customer1@email.com', '0901234567', '123 Lê Lợi, Q1, TP.HCM', 'CUSTOMER', 'ACTIVE', '2024-01-15'),
('customer2', 'pass456', 'Trần Thị B', 'customer2@email.com', '0907654321', '456 Nguyễn Huệ, Q2, TP.HCM', 'CUSTOMER', 'ACTIVE', '2024-02-20'),
('customer3', 'pass789', 'Lê Văn C', 'customer3@email.com', '0912345678', '789 Võ Văn Tần, Q3, TP.HCM', 'CUSTOMER', 'INACTIVE', '2024-03-10'),
('admin1', 'admin123', 'Phạm Thị D', 'admin@email.com', '0923456789', '12 Nguyễn Du, Q1, TP.HCM', 'ADMIN', 'ACTIVE', '2024-01-01'),
('employee1', 'emp123', 'Hoàng Văn E', 'employee@email.com', '0934567890', '34 Trần Hưng Đạo, Q5, TP.HCM', 'EMPLOYEE', 'ACTIVE', '2024-01-10');

INSERT INTO Category (name, description) VALUES
('Áo thun', 'Các loại áo thun'),
('Quần jean', 'Quần jean các kiểu'),
('Áo sơ mi', 'Áo sơ mi công sở'),
('Váy đầm', 'Váy liền thân nữ'),
('Áo khoác', 'Áo khoác các loại'),
('Quần short', 'Quần short thể thao'),
('Chân váy', 'Chân váy các kiểu');

INSERT INTO Product (name, price, imageUrl, description, categoryID) VALUES
('Áo thun cổ tròn', 150000, 'aothun1.jpg', 'Áo thun cotton mềm mại', 1),
('Áo thun cổ tim', 180000, 'aothun2.jpg', 'Áo thun form rộng', 1),
('Quần jean skinny', 350000, 'quanjean1.jpg', 'Quần jean ôm sát', 2),
('Quần jean ống rộng', 420000, 'quanjean2.jpg', 'Quần jean baggy', 2),
('Áo sơ mi trắng', 280000, 'somitrang.jpg', 'Áo sơ mi công sở', 3),
('Váy suối hoa', 450000, 'vayhoa.jpg', 'Váy maxi hoa nhí', 4),
('Áo khoác denim', 550000, 'aokhoacdenim.jpg', 'Áo khoác jean unisex', 5),
('Quần short jean', 200000, 'shortjean.jpg', 'Quần short jean', 6);

INSERT INTO ProductVariant (size, color, stockQuantity, productID) VALUES
('S', 'Trắng', 50, 1),
('M', 'Trắng', 45, 1),
('L', 'Trắng', 40, 1),
('S', 'Đen', 35, 1),
('M', 'Đen', 30, 1),
('L', 'Đen', 25, 1),
('M', 'Hồng', 35, 2),
('XL', 'Hồng', 30, 2),
('S', 'Xanh đen', 28, 3),
('M', 'Xanh đen', 25, 3),
('L', 'Xanh đen', 22, 3),
('M', 'Xanh rêu', 20, 4),
('XL', 'Xanh rêu', 18, 4),
('S', 'Trắng', 40, 5),
('M', 'Trắng', 38, 5),
('S', 'Hoa hồng', 20, 6),
('M', 'Hoa hồng', 18, 6);

INSERT INTO Cart (created_at, updated_at, userID) VALUES
('2024-03-01', '2024-03-15', 1),
('2024-03-05', '2024-03-05', 2),
('2024-03-10', '2024-03-20', 3);

INSERT INTO CartItem (cartID, productVariantID, quantity) VALUES
(1, 1, 2),
(1, 3, 1),
(1, 7, 3),
(1, 9, 1),
(1, 12, 2),
(1, 14, 1),
(2, 2, 1),
(2, 4, 2),
(2, 5, 1),
(2, 8, 1),
(2, 10, 1),
(2, 13, 1),
(2, 15, 2),
(3, 1, 1),
(3, 2, 2),
(3, 3, 1),
(3, 4, 3),
(3, 5, 1),
(3, 6, 2),
(3, 7, 1),
(3, 8, 1),
(3, 9, 2),
(3, 10, 1),
(3, 11, 1),
(3, 12, 1),
(3, 15, 1),
(3, 16, 1);