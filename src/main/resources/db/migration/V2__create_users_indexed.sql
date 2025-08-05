CREATE TABLE users_indexed (
    id SERIAL PRIMARY KEY,
    email TEXT NOT NULL,
    first_name TEXT,
    last_name TEXT,
    phone TEXT,
    country TEXT,
    city TEXT,
    zip_code TEXT,
    birth_date DATE,
    active BOOLEAN,
    role TEXT,
    status TEXT,
    created_at TIMESTAMP DEFAULT now()
);

CREATE INDEX idx_email_status_role ON users_indexed(email, status, role);
