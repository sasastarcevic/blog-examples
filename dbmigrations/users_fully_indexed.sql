DO $$
DECLARE
    i INT := 0;
    batch_size INT := 100000;
BEGIN
    WHILE i < 3000000 LOOP
        EXECUTE $sql$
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
            FROM generate_series($1, $2) AS g
        $sql$ USING i + 1, i + batch_size;

        i := i + batch_size;
    END LOOP;
END
$$;
