-- =====================================================
-- Aveneer Senior High School - Enrollment System
-- MySQL / phpMyAdmin database dump
-- =====================================================
-- Steps:
-- 1. Open phpMyAdmin
-- 2. Click "New" -> create database "aveneer_db" (utf8_general_ci)
-- 3. Select aveneer_db -> Import -> choose this file -> Go
-- =====================================================

CREATE DATABASE IF NOT EXISTS `aveneer_db`
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;
USE `aveneer_db`;

-- -----------------------------------------------------
-- Users (admins + students login info)
-- -----------------------------------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users` (
  `user_id`   INT(11) NOT NULL AUTO_INCREMENT,
  `username`  VARCHAR(60) NOT NULL UNIQUE,
  `password`  VARCHAR(255) NOT NULL,
  `role`      ENUM('ADMIN','STUDENT') NOT NULL,
  `full_name` VARCHAR(120) NOT NULL,
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- -----------------------------------------------------
-- Students (enrollment records)
-- -----------------------------------------------------
DROP TABLE IF EXISTS `students`;
CREATE TABLE `students` (
  `student_id`   INT(11) NOT NULL AUTO_INCREMENT,
  `user_id`      INT(11) DEFAULT NULL,
  `lrn`          VARCHAR(20) DEFAULT NULL,
  `first_name`   VARCHAR(60) NOT NULL,
  `last_name`    VARCHAR(60) NOT NULL,
  `middle_name`  VARCHAR(60) DEFAULT NULL,
  `gender`       ENUM('Male','Female') NOT NULL,
  `birthdate`    DATE DEFAULT NULL,
  `address`      VARCHAR(200) DEFAULT NULL,
  `contact`      VARCHAR(30) DEFAULT NULL,
  `email`        VARCHAR(100) DEFAULT NULL,
  `grade_level`  ENUM('11','12') NOT NULL,
  `strand`       ENUM('STEM','ABM','HUMSS','ICT') NOT NULL,
  `enrollee_type` ENUM('New Enrollee','Continuing','Transferee') NOT NULL,
  `school_year`  VARCHAR(20) DEFAULT NULL,
  `is_archived`  TINYINT(1) NOT NULL DEFAULT 0,
  `enrolled_at`  DATETIME DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`student_id`),
  CONSTRAINT `fk_student_user` FOREIGN KEY (`user_id`)
    REFERENCES `users` (`user_id`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- -----------------------------------------------------
-- Subjects per strand / grade / semester
-- -----------------------------------------------------
DROP TABLE IF EXISTS `subjects`;
CREATE TABLE `subjects` (
  `subject_id`  INT(11) NOT NULL AUTO_INCREMENT,
  `subject_name` VARCHAR(150) NOT NULL,
  `category`    ENUM('MAJOR','MINOR') NOT NULL,
  `grade_level` ENUM('11','12') NOT NULL,
  `strand`      ENUM('STEM','ABM','HUMSS','ICT') NOT NULL,
  `semester`    ENUM('1','2') NOT NULL,
  PRIMARY KEY (`subject_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- -----------------------------------------------------
-- Default admin account (username: admin / password: admin123)
-- -----------------------------------------------------
INSERT INTO `users` (`username`,`password`,`role`,`full_name`) VALUES
('admin','admin123','ADMIN','System Administrator');

-- -----------------------------------------------------
-- Subjects seed (based on systemDetails.txt)
-- -----------------------------------------------------

-- ============ STEM ============
INSERT INTO `subjects` (`subject_name`,`category`,`grade_level`,`strand`,`semester`) VALUES
('Pre-calculus','MAJOR','11','STEM','1'),
('Basic Calculus','MAJOR','11','STEM','2'),
('General Mathematics','MINOR','11','STEM','1'),
('Understanding Culture, Society, and Politics (UCSP)','MINOR','11','STEM','1'),
('Statistics and Probability','MINOR','11','STEM','2'),
('Personal Development','MINOR','11','STEM','2'),
('General Physics','MAJOR','12','STEM','1'),
('General Biology','MAJOR','12','STEM','2'),
('Oral Communication','MINOR','12','STEM','1'),
('Earth Science','MINOR','12','STEM','1'),
('Empowerment Technologies','MINOR','12','STEM','2'),
('Entrepreneurship','MINOR','12','STEM','2');

-- ============ ABM ============
INSERT INTO `subjects` (`subject_name`,`category`,`grade_level`,`strand`,`semester`) VALUES
('Fundamentals of Accountancy, Business, and Management 1 (FABM 1)','MAJOR','11','ABM','1'),
('Business Mathematics','MAJOR','11','ABM','2'),
('General Mathematics','MINOR','11','ABM','1'),
('Understanding Culture, Society, and Politics (UCSP)','MINOR','11','ABM','1'),
('Statistics and Probability','MINOR','11','ABM','2'),
('Personal Development','MINOR','11','ABM','2'),
('Fundamentals of Accountancy, Business, and Management 2 (FABM 2)','MAJOR','12','ABM','1'),
('Organization and Management','MAJOR','12','ABM','2'),
('Oral Communication','MINOR','12','ABM','1'),
('Earth and Life Science','MINOR','12','ABM','1'),
('Empowerment Technologies','MINOR','12','ABM','2'),
('Entrepreneurship','MINOR','12','ABM','2');

-- ============ HUMSS ============
INSERT INTO `subjects` (`subject_name`,`category`,`grade_level`,`strand`,`semester`) VALUES
('Philippine Politics and Governance (PPG)','MAJOR','11','HUMSS','1'),
('Discipline and Ideas in the Social Sciences (DISS)','MAJOR','11','HUMSS','2'),
('General Mathematics','MINOR','11','HUMSS','1'),
('Understanding Culture, Society, and Politics (UCSP)','MINOR','11','HUMSS','1'),
('Statistics and Probability','MINOR','11','HUMSS','2'),
('Personal Development','MINOR','11','HUMSS','2'),
('Community Engagement, Solidarity, and Citizenship (CESC)','MAJOR','12','HUMSS','1'),
('Trends, Networks, and Critical Thinking in the 21st Century Culture (TRENDS)','MAJOR','12','HUMSS','2'),
('Oral Communication','MINOR','12','HUMSS','1'),
('Earth Science','MINOR','12','HUMSS','1'),
('Empowerment Technologies','MINOR','12','HUMSS','2'),
('Entrepreneurship','MINOR','12','HUMSS','2');

-- ============ ICT ============
INSERT INTO `subjects` (`subject_name`,`category`,`grade_level`,`strand`,`semester`) VALUES
('Computer Programming','MAJOR','11','ICT','1'),
('Data Structures','MAJOR','11','ICT','2'),
('General Mathematics','MINOR','11','ICT','1'),
('Understanding Culture, Society, and Politics (UCSP)','MINOR','11','ICT','1'),
('Statistics and Probability','MINOR','11','ICT','2'),
('Personal Development','MINOR','11','ICT','2'),
('Web Development','MAJOR','12','ICT','1'),
('Capstone Project / Work Immersion','MAJOR','12','ICT','2'),
('Oral Communication','MINOR','12','ICT','1'),
('Earth Science','MINOR','12','ICT','1'),
('Empowerment Technologies','MINOR','12','ICT','2'),
('Entrepreneurship','MINOR','12','ICT','2');
