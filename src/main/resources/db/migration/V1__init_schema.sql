CREATE TABLE app_user (
                          id BIGSERIAL PRIMARY KEY,
                          name VARCHAR(100) NOT NULL,
                          email VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE category (
                          id BIGSERIAL PRIMARY KEY,
                          name VARCHAR(50) NOT NULL,
                          type VARCHAR(10) NOT NULL -- 'INCOME' or 'EXPENSE'
);

CREATE TABLE transaction (
                             id BIGSERIAL PRIMARY KEY,
                             description VARCHAR(100) NOT NULL,
                             amount DECIMAL(10, 2) NOT NULL,
                             date DATE NOT NULL,
                             type VARCHAR(10) NOT NULL, -- 'INCOME' or 'EXPENSE'
                             category_id BIGINT REFERENCES category(id),
                             user_id BIGINT REFERENCES app_user(id) NOT NULL
);

CREATE TABLE fixed_cost (
                            id BIGSERIAL PRIMARY KEY,
                            description VARCHAR(100) NOT NULL,
                            amount DECIMAL(10, 2) NOT NULL,
                            due_day INT NOT NULL,
                            category_id BIGINT REFERENCES category(id),
                            user_id BIGINT REFERENCES app_user(id) NOT NULL
);

INSERT INTO app_user (name, email) VALUES ('Test User', 'test@fintrack.com');
INSERT INTO category (name, type) VALUES ('Salary', 'INCOME'), ('Food', 'EXPENSE');