CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL -- ADMIN, ANALYST, VIEWER
);

CREATE TABLE IF NOT EXISTS records (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    amount DECIMAL(15, 2) NOT NULL,
    type VARCHAR(20) NOT NULL, -- INCOME, EXPENSE
    category VARCHAR(50) NOT NULL,
    date DATE NOT NULL,
    notes TEXT
);

-- Insert a default admin user if not exists (password is 'admin' hashed using BCrypt)
-- We will use a script to generate or we can insert bare minimum here if needed.
-- But since we are using Spring Security, we should create an auth endpoint for registration.
