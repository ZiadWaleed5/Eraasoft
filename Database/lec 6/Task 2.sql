ALTER TABLE Customers
MODIFY (email NOT NULL);

ALTER TABLE Users
ADD CONSTRAINT uk_users_username UNIQUE (username);

ALTER TABLE Orders
ADD CONSTRAINT fk_orders_customer FOREIGN KEY (customer_id) REFERENCES Customers(id);

ALTER TABLE Accounts
ADD CONSTRAINT chk_accounts_balance CHECK (balance >= 0);

ALTER TABLE Departments
ADD CONSTRAINT pk_departments PRIMARY KEY (dept_id);
