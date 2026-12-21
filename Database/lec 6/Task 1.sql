CREATE TABLE Employees (
    id NUMBER PRIMARY KEY,
    name VARCHAR2(100),
    age NUMBER CONSTRAINT chk_emp_age CHECK (age >= 18)
);

CREATE TABLE Staff (
    id NUMBER PRIMARY KEY,
    name VARCHAR2(100),
    salary NUMBER CONSTRAINT chk_staff_salary CHECK (salary BETWEEN 3000 AND 10000)
);

ALTER TABLE Products
ADD CONSTRAINT chk_prod_price CHECK (price > 0);

CREATE TABLE Students (
    id NUMBER PRIMARY KEY,
    name VARCHAR2(100),
    grade CHAR(1) CONSTRAINT chk_student_grade CHECK (grade BETWEEN 'A' AND 'F')
);
