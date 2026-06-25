-- ============================================================
-- OhMyJava 微服务脚手架 - 数据库初始化脚本 (PostgreSQL)
-- 执行顺序：先执行此脚本创建库表，再启动服务
-- ============================================================

-- 创建数据库（需要在 PostgreSQL 命令行中执行，或使用 createdb 命令）
-- CREATE DATABASE ohmyjava WITH ENCODING = 'UTF8' LC_COLLATE = 'en_US.UTF-8' LC_CTYPE = 'en_US.UTF-8';

-- 连接到 ohmyjava 数据库后执行以下脚本

-- ----------------------------
-- 1. 系统用户表
-- ----------------------------
DROP TABLE IF EXISTS sys_user;
CREATE TABLE sys_user
(
    id BIGSERIAL PRIMARY KEY,
    username    VARCHAR(64)  NOT NULL,
    password    VARCHAR(128) NOT NULL,
    nickname    VARCHAR(64)  DEFAULT NULL,
    email       VARCHAR(128) DEFAULT NULL,
    phone       VARCHAR(32)  DEFAULT NULL,
    status      SMALLINT     DEFAULT 1,
    create_time TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    deleted     SMALLINT     DEFAULT 0
);

-- 添加表注释
COMMENT ON TABLE sys_user IS '系统用户表';
COMMENT ON COLUMN sys_user.id IS '用户ID';
COMMENT ON COLUMN sys_user.username IS '用户名';
COMMENT ON COLUMN sys_user.password IS '密码';
COMMENT ON COLUMN sys_user.nickname IS '昵称';
COMMENT ON COLUMN sys_user.email IS '邮箱';
COMMENT ON COLUMN sys_user.phone IS '手机号';
COMMENT ON COLUMN sys_user.status IS '状态（0：禁用，1：正常）';
COMMENT ON COLUMN sys_user.create_time IS '创建时间';
COMMENT ON COLUMN sys_user.update_time IS '更新时间';
COMMENT ON COLUMN sys_user.deleted IS '删除标志（0：未删除，1：已删除）';

-- 创建索引
CREATE INDEX idx_sys_user_username ON sys_user (username);

-- ----------------------------
-- 2. 初始化测试数据
-- ----------------------------
INSERT INTO sys_user (username, password, nickname, email, phone, status)
VALUES ('admin', '123456', '管理员', 'admin@ohmyjava.com', '13800000000', 1),
       ('zhangsan', '123456', '张三', 'zhangsan@ohmyjava.com', '13800000001', 1),
       ('lisi', '123456', '李四', 'lisi@ohmyjava.com', '13800000002', 1);
