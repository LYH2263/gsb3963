SET NAMES utf8mb4;

CREATE DATABASE IF NOT EXISTS contact_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE contact_db;

-- Users table
DROP TABLE IF EXISTS users;
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码 (BCrypt)'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- Staff table
DROP TABLE IF EXISTS staff;
CREATE TABLE staff (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    gender VARCHAR(10) NOT NULL COMMENT '性别',
    phone VARCHAR(20) NOT NULL COMMENT '电话',
    address VARCHAR(255) COMMENT '地址',
    zip_code VARCHAR(10) COMMENT '邮政编码'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='人员信息表';

-- Seed data
-- 账号: admin / 密码: 123456
-- Using the verified hash that matched in the user's previous test
INSERT INTO users (username, password) VALUES 
('admin', '$2a$10$3q1rV2iO7MlclDTDdWVZLu5wg0UQi12/F03j.iurc4QgvY1ENOFi.');

INSERT INTO staff (name, gender, phone, address, zip_code) VALUES 
('张三', '男', '13800138000', '北京市海淀区中关村软件园', '100089'),
('李四', '女', '13912345678', '上海市浦东新区张江高科技园区', '201203'),
('王五', '男', '13788889999', '广州市天河区核心商务区', '510620'),
('赵六', '女', '13655554444', '深圳市南山区科技园', '518057'),
('孙七', '男', '13522221111', '杭州市西湖区西湖科技园', '310012');
