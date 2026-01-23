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

INSERT INTO customers (name) VALUES
                                 ('Alice'),
                                 ('Bob'),
                                 ('Charlie');

INSERT INTO bank_accounts (account_number, balance, customer_id) VALUES
                                                                     ('A001', 1000.00, 1),
                                                                     ('A002', 500.00, 1),
                                                                     ('B001', 1500.00, 2),
                                                                     ('C001', 300.00, 3);

SELECT
    c.id AS customer_id,
    c.name,
    b.account_number,
    b.balance
FROM customers c
         JOIN bank_accounts b ON c.id = b.customer_id;
