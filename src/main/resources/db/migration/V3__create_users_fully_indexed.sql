CREATE TABLE users_fully_indexed (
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

-- Auto-generated SQL index creation script


CREATE INDEX idx_fi_phone_city_active ON users_fully_indexed(phone, city, active);
CREATE INDEX idx_fi_phone_city_role ON users_fully_indexed(phone, city, role);
CREATE INDEX idx_fi_phone_city_status ON users_fully_indexed(phone, city, status);
CREATE INDEX idx_fi_phone_city_created_at ON users_fully_indexed(phone, city, created_at);
CREATE INDEX idx_fi_phone_zip_code_birth_date ON users_fully_indexed(phone, zip_code, birth_date);
CREATE INDEX idx_fi_phone_zip_code_active ON users_fully_indexed(phone, zip_code, active);
CREATE INDEX idx_fi_phone_birth_date_created_at ON users_fully_indexed(phone, birth_date, created_at);
CREATE INDEX idx_fi_phone_active_role ON users_fully_indexed(phone, active, role);
CREATE INDEX idx_fi_phone_active_status ON users_fully_indexed(phone, active, status);
CREATE INDEX idx_fi_phone_active_created_at ON users_fully_indexed(phone, active, created_at);
CREATE INDEX idx_fi_phone_role_status ON users_fully_indexed(phone, role, status);
CREATE INDEX idx_fi_phone_role_created_at ON users_fully_indexed(phone, role, created_at);
CREATE INDEX idx_fi_phone_status_created_at ON users_fully_indexed(phone, status, created_at);
CREATE INDEX idx_fi_country_city_zip_code ON users_fully_indexed(country, city, zip_code);
CREATE INDEX idx_fi_country_city_birth_date ON users_fully_indexed(country, city, birth_date);
CREATE INDEX idx_fi_country_city_active ON users_fully_indexed(country, city, active);
CREATE INDEX idx_fi_country_city_role ON users_fully_indexed(country, city, role);
CREATE INDEX idx_fi_country_city_status ON users_fully_indexed(country, city, status);
CREATE INDEX idx_fi_country_city_created_at ON users_fully_indexed(country, city, created_at);
CREATE INDEX idx_fi_country_zip_code_birth_date ON users_fully_indexed(country, zip_code, birth_date);
CREATE INDEX idx_fi_country_zip_code_active ON users_fully_indexed(country, zip_code, active);
