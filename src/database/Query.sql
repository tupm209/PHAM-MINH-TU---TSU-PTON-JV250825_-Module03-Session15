create database ss15;
use ss15;

create table Products(
    product_id int primary key  auto_increment,
    product_name varchar(100) not null unique ,
    product_price float not null check ( product_price > 0 ),
    product_title varchar(200) not null ,
    product_created date not null ,
    product_catalog varchar(100) not null ,
    product_status bit default 1
);

INSERT INTO Products (product_name, product_price, product_title, product_created, product_catalog, product_status) VALUES
                                                                                                                        ('iPhone 15 Pro Max', 34990000, 'Điện thoại Apple cao cấp nhất 2023', '2023-09-15', 'Smartphone', 1),
                                                                                                                        ('Samsung Galaxy S24 Ultra', 29990000, 'Siêu phẩm AI từ Samsung', '2024-01-20', 'Smartphone', 1),
                                                                                                                        ('MacBook Air M3', 27500000, 'Laptop mỏng nhẹ hiệu năng cao', '2024-03-10', 'Laptop', 1),
                                                                                                                        ('Sony WH-1000XM5', 8490000, 'Tai nghe chống ồn hàng đầu', '2023-05-12', 'Accessories', 1),
                                                                                                                        ('iPad Pro M2 11 inch', 21990000, 'Máy tính bảng chuyên nghiệp', '2023-11-05', 'Tablet', 0),
                                                                                                                        ('Dell XPS 13 Plus', 45000000, 'Laptop Windows sang trọng', '2023-08-22', 'Laptop', 1),
                                                                                                                        ('Apple Watch Series 9', 10200000, 'Đồng hồ thông minh theo dõi sức khỏe', '2023-10-01', 'Watch', 1),
                                                                                                                        ('Logitech MX Master 3S', 2450000, 'Chuột công việc tốt nhất', '2023-02-14', 'Accessories', 1),
                                                                                                                        ('Kindle Paperwhite 5', 3950000, 'Máy đọc sách màn hình 6.8 inch', '2023-06-30', 'E-reader', 0),
                                                                                                                        ('AirPods Pro Gen 2', 5990000, 'Tai nghe True Wireless từ Apple', '2023-12-25', 'Accessories', 1);

-- Lấy tất cả thông tin sản phẩm
DELIMITER //
create procedure get_all_products()
begin
    select * from  Products;
end //

-- Kiểm tra sự tồn tại của danh mục
DELIMITER //
create procedure check_catalog_exists(in_product_catalog varchar(100))
begin
    select count(product_catalog) from Products where product_catalog = in_product_catalog;
end //

-- Thêm mới một sản phẩm
DELIMITER //
create procedure add_product(in_product_name varchar(100), in_product_price float, in_product_title varchar(200), in_product_created date, in_product_catalog varchar(100), in_product_status bit)
begin
    insert into
        Products(product_name, product_price, product_title, product_created, product_catalog, product_status)
            VALUES (in_product_name, in_product_price, in_product_title, in_product_created, in_product_catalog, in_product_status);
end //

-- Tìm sản phẩm bằng id
DELIMITER //
create  procedure find_product_by_id(in_product_id int)
begin
    select * from  Products where product_id = in_product_id;
end //

-- Cập nhật một sản phẩm theo mã sản phẩm
DELIMITER //
create  procedure update_product_by_id(in_product_id int, in_product_name varchar(100), in_product_price float, in_product_title varchar(200), in_product_created date, in_product_catalog varchar(100), in_product_status bit)
begin
    update Products
    set product_name = in_product_name,
        product_price = in_product_price,
        product_title = in_product_title,
        product_created = in_product_created,
        product_status = in_product_status,
        product_catalog = in_product_catalog
    where product_id = in_product_id;
end //

-- Xóa một sản phẩm theeo mã sản phẩm
DELIMITER //
create  procedure delete_product_by_id(in_product_id int)
begin
    delete from Products where product_id = in_product_id;
end //

-- Lấy thông tin sản phẩm theo mã sản phẩm
DELIMITER //
create  procedure get_product_infomation_by_id(in_product_id int)
begin
    select * from Products where product_id = in_product_id;
end //

-- Tìm kiếm sản phẩm theo tên sản phẩm (tương đối)
DELIMITER //
create  procedure get_product_by_name(in_product_name varchar(100))
begin
    select * from Products where product_name LIKE concat('%',in_product_name,'%');
end //

-- Thống kê số lượng sản phẩm theo danh mục
DELIMITER //
create  procedure sp_count_products_by_category()
begin
    select product_catalog, count(*)
        from Products
        group by product_catalog;
end //