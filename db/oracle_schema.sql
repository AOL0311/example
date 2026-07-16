-- =============================================
-- Food Choose Service - Oracle Database Schema
-- =============================================
-- 
-- 这个脚本用于在 Oracle 数据库中初始化 Food Choose Service 所需的表
-- 
-- 使用方法:
-- 1. 连接到 Oracle 数据库
-- 2. 运行此脚本
-- =============================================

-- 创建 FOOD 表存储食物信息
CREATE TABLE FOOD (
    FOOD_ID     NUMBER(10)      NOT NULL,
    FOOD_TYPE   VARCHAR2(50)    NOT NULL,
    FOOD_NAME   VARCHAR2(100)   NOT NULL,
    PRICE       NUMBER(10,2)    NOT NULL,
    CREATED_AT  TIMESTAMP       DEFAULT SYSDATE,
    UPDATED_AT  TIMESTAMP       DEFAULT SYSDATE,
    PRIMARY KEY (FOOD_ID)
);

-- 创建 FOOD_TYPE 表存储食物类型
CREATE TABLE FOOD_TYPE (
    TYPE_ID     NUMBER(10)      NOT NULL,
    TYPE_NAME   VARCHAR2(50)    NOT NULL,
    DESCRIPTION VARCHAR2(200),
    CREATED_AT  TIMESTAMP       DEFAULT SYSDATE,
    PRIMARY KEY (TYPE_ID)
);

-- 创建序列用于自动生成 ID
CREATE SEQUENCE FOOD_SEQ
    START WITH 1
    INCREMENT BY 1
    NOMAXVALUE
    NOCYCLE;

CREATE SEQUENCE FOOD_TYPE_SEQ
    START WITH 1
    INCREMENT BY 1
    NOMAXVALUE
    NOCYCLE;

-- 插入初始数据
-- 插入食物类型
INSERT INTO FOOD_TYPE (TYPE_ID, TYPE_NAME, DESCRIPTION)
VALUES (FOOD_TYPE_SEQ.NEXTVAL, 'seaFood', '海鲜');

INSERT INTO FOOD_TYPE (TYPE_ID, TYPE_NAME, DESCRIPTION)
VALUES (FOOD_TYPE_SEQ.NEXTVAL, 'meat', '肉类');

-- 插入食物数据
-- 魚 (海鲜)
INSERT INTO FOOD (FOOD_ID, FOOD_TYPE, FOOD_NAME, PRICE)
VALUES (FOOD_SEQ.NEXTVAL, 'seaFood', '魚', 50);

-- 牛肉 (肉类)
INSERT INTO FOOD (FOOD_ID, FOOD_TYPE, FOOD_NAME, PRICE)
VALUES (FOOD_SEQ.NEXTVAL, 'meat', '牛肉', 100);

-- 提交所有更改
COMMIT;

-- 显示表结构
DESC FOOD;
DESC FOOD_TYPE;

-- 验证数据插入
SELECT * FROM FOOD;
SELECT * FROM FOOD_TYPE;
