-- database.sql

CREATE TABLE customers (
                           id SERIAL PRIMARY KEY,
                           name VARCHAR(100) NOT NULL
);

CREATE TABLE bank_accounts (
                               id SERIAL PRIMARY KEY,
                               account_number VARCHAR(50) NOT NULL,
                               balance DOUBLE PRECISION,
                               customer_id INT REFERENCES customers(id)
);
