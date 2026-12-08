


CREATE TABLE Employee (
    id NUMBER PRIMARY KEY,
    name VARCHAR2(100),
    age NUMBER
);



CREATE TABLE Phone (
    id NUMBER PRIMARY KEY,
    phoneNumber VARCHAR2(20),
    employee_id NUMBER UNIQUE,
    CONSTRAINT fk_phone_employee FOREIGN KEY (employee_id) REFERENCES Employee(id)
);


SELECT * FROM Employee;
SELECT * FROM Phone;