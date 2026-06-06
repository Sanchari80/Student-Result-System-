-- ============================================================
--  SE-409  Advanced Enterprise Java
--  Student Result System – Database Setup
--  Student : Sanchari Karmakar
--  ID      : 0272230005101003
-- ============================================================

-- 1. Create (or switch to) the database
CREATE DATABASE IF NOT EXISTS student_result_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE student_result_db;

-- 2. Drop the table if it already exists (clean run)
DROP TABLE IF EXISTS students;

-- 3. Create the students table
CREATE TABLE students (
    id          BIGINT       NOT NULL PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    subject1    INT          NOT NULL,
    subject2    INT          NOT NULL,
    subject3    INT          NOT NULL,
    total       INT          NOT NULL,
    grade       VARCHAR(5)   NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 4. (Optional) sample SELECT to verify after Java inserts
-- SELECT * FROM students ORDER BY id;
