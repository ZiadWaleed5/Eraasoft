ALTER TABLE Orders
DISABLE CONSTRAINT fk_customer_order;

ALTER TABLE Products
DISABLE ALL TRIGGERS;

ALTER TABLE Accounts
DISABLE CONSTRAINT chk_accounts_balance;

ALTER TABLE Departments
DISABLE CONSTRAINT pk_departments;
