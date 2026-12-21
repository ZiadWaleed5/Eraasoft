ALTER TABLE Orders
ENABLE CONSTRAINT fk_customer_order;

BEGIN
    FOR c IN (SELECT constraint_name FROM user_constraints WHERE table_name = 'PRODUCTS' AND status = 'DISABLED') LOOP
        EXECUTE IMMEDIATE 'ALTER TABLE Products ENABLE CONSTRAINT ' || c.constraint_name;
    END LOOP;
END;
/

ALTER TABLE Staff
ENABLE CONSTRAINT chk_staff_salary;

ALTER TABLE Departments
ENABLE CONSTRAINT pk_departments;
