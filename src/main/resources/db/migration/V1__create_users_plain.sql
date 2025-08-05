CREATE TABLE users_plain (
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
