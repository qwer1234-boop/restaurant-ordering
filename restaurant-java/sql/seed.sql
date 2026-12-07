-- ============================================================
-- 模拟餐厅点餐系统 · MySQL 初始数据脚本
-- 执行方式：mysql -u root -p restaurant < seed.sql
-- 注意：需先执行 schema.sql 建库建表
-- ============================================================

USE restaurant;

-- 清空数据（按依赖倒序）
DELETE FROM order_item;
DELETE FROM orders;
DELETE FROM dish;
DELETE FROM dining_table;
DELETE FROM category;
DELETE FROM owner_account;

-- 重置自增序列
ALTER TABLE category      AUTO_INCREMENT = 1;
ALTER TABLE dish          AUTO_INCREMENT = 1;
ALTER TABLE orders        AUTO_INCREMENT = 1;
ALTER TABLE order_item    AUTO_INCREMENT = 1;
ALTER TABLE dining_table  AUTO_INCREMENT = 1;
ALTER TABLE owner_account AUTO_INCREMENT = 1;

-- ------------------------------------------------------------
-- 菜品分类
-- ------------------------------------------------------------
INSERT INTO category (id, name, sort_order) VALUES
  (1, '热菜', 1),
  (2, '凉菜', 2),
  (3, '主食', 3),
  (4, '饮品', 4);

-- ------------------------------------------------------------
-- 菜品
-- ------------------------------------------------------------
INSERT INTO dish (category_id, name, price, emoji, description, sales, stock) VALUES
  (1, '宫保鸡丁', 28.00, '🍗', '经典川菜，微辣下饭',   326, 100),
  (1, '红烧肉',   36.00, '🥩', '肥而不腻，入口即化',   289, 60),
  (1, '麻婆豆腐', 18.00, '🌶️', '麻辣鲜香，嫩滑入味',   210, 120),
  (1, '清蒸鲈鱼', 48.00, '🐟', '鲜嫩清爽，原汁原味',   156, 30),
  (2, '凉拌黄瓜',  8.00, '🥒', '爽脆开胃',             402, 200),
  (2, '口水鸡',   26.00, '🐔', '麻辣鲜香，回味无穷',   188, 50),
  (2, '皮蛋豆腐', 12.00, '🥗', '清凉嫩滑',             143, 80),
  (3, '扬州炒饭', 16.00, '🍚', '粒粒分明，配料丰富',   351, 150),
  (3, '手工水饺', 20.00, '🥟', '12只装，猪肉白菜馅',   275, 100),
  (3, '阳春面',   12.00, '🍜', '汤鲜面滑',             199, 120),
  (4, '鲜榨橙汁', 15.00, '🍊', '现点现榨',             233, 90),
  (4, '酸梅汤',    8.00, '🥤', '解辣解腻',             310, 150),
  (4, '柠檬茶',   10.00, '🍋', '清新酸甜',             264, 130);

-- ------------------------------------------------------------
-- 餐桌（8 张：4 张四人桌 + 4 张双人桌）
-- ------------------------------------------------------------
INSERT INTO dining_table (table_no, seats, status) VALUES
  ('A01', 4, 0), ('A02', 4, 0), ('A03', 4, 0), ('A04', 4, 0),
  ('B01', 2, 0), ('B02', 2, 0), ('B03', 2, 0), ('B04', 2, 0);

-- ------------------------------------------------------------
-- 校验
-- ------------------------------------------------------------
SELECT '分类' AS 表名, COUNT(*) AS 记录数 FROM category
UNION ALL SELECT '菜品',   COUNT(*) FROM dish
UNION ALL SELECT '餐桌',   COUNT(*) FROM dining_table
UNION ALL SELECT '订单',   COUNT(*) FROM orders
UNION ALL SELECT '订单明细', COUNT(*) FROM order_item;
