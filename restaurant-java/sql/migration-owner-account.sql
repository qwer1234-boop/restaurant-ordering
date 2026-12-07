-- ============================================================
-- 已有数据库升级：老板账号表
-- 执行方式：
--   mysql ... restaurant < sql/migration-owner-account.sql
-- 说明：
--   只新增 owner_account，不动订单/菜品/餐桌数据。
--   首次启动后端且表为空时，会自动创建 admin / 8888。
-- ============================================================

USE restaurant;

CREATE TABLE IF NOT EXISTS owner_account (
  id            INT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '账号ID',
  username      VARCHAR(32)  NOT NULL                COMMENT '登录用户名',
  password_hash VARCHAR(100) NOT NULL                COMMENT 'BCrypt 密码哈希',
  created_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (id),
  UNIQUE KEY uk_owner_username (username)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '老板账号表';

SELECT 'owner_account' AS 表名, COUNT(*) AS 记录数 FROM owner_account;
