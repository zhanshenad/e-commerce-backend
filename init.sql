SET NAMES utf8mb4;
CREATE DATABASE IF NOT EXISTS xly DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE xly;

-- 分类表
CREATE TABLE IF NOT EXISTS `category` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `name` varchar(50) NOT NULL COMMENT '分类名称',
  `sort_order` int DEFAULT '0' COMMENT '排序号',
  `status` tinyint DEFAULT '1' COMMENT '状态 1-启用 0-禁用',
  `description` varchar(200) DEFAULT NULL COMMENT '分类描述',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='商品分类表';

-- 商品表
CREATE TABLE IF NOT EXISTS `product` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '商品ID',
  `name` varchar(100) NOT NULL COMMENT '商品名称',
  `price` decimal(10,2) NOT NULL COMMENT '商品价格',
  `stock` int DEFAULT '0' COMMENT '库存数量',
  `description` text COMMENT '商品描述',
  `category_id` int DEFAULT NULL COMMENT '所属分类ID',
  `status` tinyint DEFAULT '1' COMMENT '状态 1-上架 0-下架',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `product_ibfk_1` (`category_id`),
  CONSTRAINT `product_ibfk_1` FOREIGN KEY (`category_id`) REFERENCES `category` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='商品表';

-- 订单表
CREATE TABLE IF NOT EXISTS `orders` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '订单ID',
  `order_no` varchar(50) NOT NULL COMMENT '订单编号',
  `product_id` int NOT NULL COMMENT '商品ID',
  `quantity` int NOT NULL COMMENT '购买数量',
  `total_price` decimal(10,2) NOT NULL COMMENT '订单总价',
  `status` tinyint DEFAULT '0' COMMENT '状态 0-待付款 1-已付款 2-已发货 3-已完成 4-已取消',
  `customer_name` varchar(50) DEFAULT NULL COMMENT '客户姓名',
  `customer_phone` varchar(20) DEFAULT NULL COMMENT '客户电话',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `order_no` (`order_no`),
  KEY `orders_ibfk_1` (`product_id`),
  CONSTRAINT `orders_ibfk_1` FOREIGN KEY (`product_id`) REFERENCES `product` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='订单表';

-- 分类测试数据
INSERT INTO `category` (`id`, `name`, `sort_order`, `status`, `description`, `create_time`) VALUES
(1, '电子产品', 1, 1, '手机、电脑、配件等电子产品', '2026-05-18 15:11:00'),
(2, '服装鞋帽', 2, 1, '各类服装、鞋子、帽子等', '2026-05-18 15:11:00'),
(3, '食品饮料', 3, 1, '各类食品和饮料', '2026-05-18 15:11:00'),
(4, '图书文具', 4, 1, '图书、文具等学习用品', '2026-05-18 15:11:00'),
(5, '家居生活', 5, 1, '家居用品和日常生活用品', '2026-05-18 15:11:00'),
(6, '文化艺术', 10, 1, '文化艺术商品', '2026-05-18 18:55:39'),
(7, '宗教民族', 12, 1, '各民族或者宗教的特色产品', '2026-05-18 19:20:12');

-- 商品测试数据
INSERT INTO `product` (`id`, `name`, `price`, `stock`, `description`, `category_id`, `status`, `create_time`) VALUES
(1, 'iPhone 15 Pro', 7999.00, 100, '苹果最新旗舰手机，A17 Pro芯片', 1, 1, '2026-05-18 15:11:00'),
(2, '机械键盘', 399.00, 200, '青轴机械键盘，RGB背光', 1, 1, '2026-05-18 15:11:00'),
(3, '运动T恤', 129.00, 500, '透气速干运动T恤', 2, 1, '2026-05-18 15:11:00'),
(4, '牛仔裤', 259.00, 300, '修身直筒牛仔裤', 2, 1, '2026-05-18 15:11:00'),
(5, '有机绿茶', 68.00, 1000, '高山有机绿茶，清香怡人', 3, 1, '2026-05-18 15:11:00'),
(6, '编程入门书籍', 45.00, 800, 'Java编程入门到精通', 4, 1, '2026-05-18 15:11:00'),
(7, '智能台灯', 159.00, 150, '护眼智能台灯，三档调光', 5, 1, '2026-05-18 15:11:00'),
(8, '无线耳机', 299.00, 400, '蓝牙5.0无线耳机，降噪', 1, 1, '2026-05-18 15:11:00'),
(9, '《夜中的星空》', 6500.00, 1, '梵高名作', 6, 1, '2026-05-18 18:57:56'),
(10, '回族猪肉', 2.00, 200, '来自回族的猪肉', 7, 1, '2026-05-18 19:25:48');

-- 订单测试数据
INSERT INTO `orders` (`id`, `order_no`, `product_id`, `quantity`, `total_price`, `status`, `customer_name`, `customer_phone`, `create_time`) VALUES
(1, 'DD20240501001', 1, 1, 7999.00, 3, '张三', '13800138001', '2026-05-18 15:11:00'),
(2, 'DD20240501002', 2, 2, 798.00, 2, '李四', '13800138002', '2026-05-18 15:11:00'),
(3, 'DD20240502001', 3, 3, 387.00, 3, '王五', '13800138003', '2026-05-18 15:11:00'),
(4, 'DD20240502002', 6, 5, 225.00, 0, '赵六', '13800138004', '2026-05-18 15:11:00'),
(5, 'DD20240503001', 7, 1, 159.00, 1, '钱七', '13800138005', '2026-05-18 15:11:00'),
(6, 'DD20240503002', 5, 10, 680.00, 3, '孙八', '13800138006', '2026-05-18 15:11:00'),
(7, 'DD20240504001', 4, 2, 518.00, 3, '周九', '13800138007', '2026-05-18 15:11:00'),
(8, 'DD20240504002', 8, 1, 299.00, 2, '吴十', '13800138008', '2026-05-18 15:11:00'),
(9, 'DD2026051819262555', 10, 10, 20.00, 3, '张三', '19374751914', '2026-05-18 19:26:25'),
(10, 'DD2026051819021193', 9, 1, 6500.00, 3, '姚泽翔', '13504015716', '2026-05-18 19:02:11');
