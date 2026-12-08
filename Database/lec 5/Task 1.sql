CREATE TABLE Player (
    id NUMBER NOT NULL UNIQUE,
    name VARCHAR2(100) UNIQUE,
    age NUMBER
);

CREATE TABLE Manger (
    id NUMBER NOT NULL,
    name VARCHAR2(100),
    salary NUMBER(10, 2),
    CONSTRAINT manger_id_name_uk UNIQUE (id, name)
);

DROP TABLE Manger;

CREATE TABLE Manger (
    id NUMBER PRIMARY KEY,
    name VARCHAR2(100),
    age NUMBER
);


SELECT * FROM Player;
SELECT * FROM Manger;