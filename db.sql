CREATE DATABASE courses;

USE courses;

CREATE TABLE categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT
);

CREATE TABLE courses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    category_id BIGINT NOT NULL,

    CONSTRAINT fk_course_category
        FOREIGN KEY (category_id)
        REFERENCES categories(id)
);

CREATE TABLE students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);


CREATE TABLE student_course (
    student_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,

    PRIMARY KEY (student_id, course_id),

    CONSTRAINT fk_studentcourse_student
        FOREIGN KEY (student_id)
        REFERENCES students(id),

    CONSTRAINT fk_studentcourse_course
        FOREIGN KEY (course_id)
        REFERENCES courses(id)
);

