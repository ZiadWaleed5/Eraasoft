ALTER TABLE Employees
DROP CONSTRAINT chk_salary;

ALTER TABLE Users
DROP UNIQUE (email);

ALTER TABLE Products
DROP PRIMARY KEY;

ALTER TABLE Orders
DROP CONSTRAINT fk_order_customer;

ALTER TABLE Contacts
MODIFY (phone NULL);
