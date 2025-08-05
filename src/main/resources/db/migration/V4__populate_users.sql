INSERT INTO users_indexed (
    email, first_name, last_name, phone, country, city,
    zip_code, birth_date, active, role, status
)
SELECT
    'user' || g || '@example.com',
    'First' || g,
    'Last' || g,
    '+381601234' || (g % 1000),
    'Serbia',
    CASE WHEN g % 3 = 0 THEN 'Belgrade' ELSE 'Novi Sad' END,
    '11000',
    DATE '1990-01-01' + (g % 1000),
    g % 2 = 0,
    CASE WHEN g % 10 = 0 THEN 'ADMIN' ELSE 'USER' END,
    CASE WHEN g % 2 = 0 THEN 'ACTIVE' ELSE 'INACTIVE' END
FROM generate_series(1, 100000) AS g;


INSERT INTO users_plain (
    email, first_name, last_name, phone, country, city,
    zip_code, birth_date, active, role, status
)
SELECT
    'user' || g || '@example.com',
    'First' || g,
    'Last' || g,
    '+381601234' || (g % 1000),
    'Serbia',
    CASE WHEN g % 3 = 0 THEN 'Belgrade' ELSE 'Novi Sad' END,
    '11000',
    DATE '1990-01-01' + (g % 1000),
    g % 2 = 0,
    CASE WHEN g % 10 = 0 THEN 'ADMIN' ELSE 'USER' END,
    CASE WHEN g % 2 = 0 THEN 'ACTIVE' ELSE 'INACTIVE' END
FROM generate_series(1, 100000) AS g;

INSERT INTO users_fully_indexed (
    email, first_name, last_name, phone, country, city,
    zip_code, birth_date, active, role, status
)
SELECT
    'user' || g || '@example.com',
    'First' || g,
    'Last' || g,
    '+381601234' || (g % 1000),
    'Serbia',
    CASE WHEN g % 3 = 0 THEN 'Belgrade' ELSE 'Novi Sad' END,
    '11000',
    DATE '1990-01-01' + (g % 1000),
    g % 2 = 0,
    CASE WHEN g % 10 = 0 THEN 'ADMIN' ELSE 'USER' END,
    CASE WHEN g % 2 = 0 THEN 'ACTIVE' ELSE 'INACTIVE' END
FROM generate_series(1, 100000) AS g;
