SELECT employee_name, department_name
FROM employees
NATURAL JOIN departments;

SELECT o.order_id, o.order_date, c.customer_name
FROM orders o
NATURAL JOIN customers c;

SELECT student_name, course_name
FROM students
NATURAL JOIN enrollments
NATURAL JOIN courses;

SELECT project_name, employee_name
FROM projects
NATURAL JOIN project_assignments
NATURAL JOIN employees;

SELECT invoice_id, quantity, price, product_name
FROM invoice_details
NATURAL JOIN products;

SELECT book_title, author_name
FROM books
NATURAL JOIN authors;

SELECT class_id, schedule_time, room_number, instructor_name
FROM class_schedules
NATURAL JOIN instructors;

SELECT supplier_name, product_name
FROM suppliers
NATURAL JOIN products;

SELECT order_id, order_date, shipping_address, shipping_date, shipping_status
FROM orders
NATURAL JOIN shipping_details;

SELECT first_name, last_name, job_title
FROM employees
NATURAL JOIN jobs;
