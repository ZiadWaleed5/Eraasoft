SELECT e.employee_name, d.department_name
FROM employees e
LEFT OUTER JOIN departments d ON e.department_id = d.department_id;

SELECT p.product_name, c.category_name
FROM products p
LEFT JOIN categories c ON p.category_id = c.category_id;

SELECT s.student_name, e.course_id
FROM students s
LEFT OUTER JOIN enrollments e ON s.student_id = e.student_id;

SELECT o.order_id, o.order_date, c.customer_name
FROM orders o
LEFT JOIN customers c ON o.customer_id = c.customer_id;

SELECT d.department_name, m.employee_name AS manager_name
FROM departments d
LEFT OUTER JOIN employees m ON d.manager_id = m.employee_id;

SELECT b.book_title, a.author_name
FROM books b
LEFT JOIN authors a ON b.author_id = a.author_id;

SELECT i.invoice_id, i.invoice_date, p.payment_status
FROM invoices i
LEFT JOIN payments p ON i.invoice_id = p.invoice_id;

SELECT e.employee_name, pa.project_name
FROM employees e
LEFT JOIN projects_assigned pa ON e.employee_id = pa.employee_id;
