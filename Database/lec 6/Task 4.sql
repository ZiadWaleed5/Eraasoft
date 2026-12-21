ALTER TABLE Students
RENAME CONSTRAINT chk_age TO check_min_age;

ALTER TABLE Employees
RENAME CONSTRAINT fk_emp_dept TO fk_employee_department;

ALTER TABLE Users
RENAME CONSTRAINT pk_users TO pk_users_id;

ALTER TABLE Users
RENAME CONSTRAINT uk_users_username TO uk_user_name;
