BEGIN;

TRUNCATE TABLE work_requests, employees, departments, positions CASCADE;

INSERT INTO departments (department_id, name)
SELECT
    ('10000000-0000-0000-0000-' || LPAD(g::text, 12, '0'))::uuid,
    'Department ' || g
FROM generate_series(1, 20) AS g;

INSERT INTO positions (position_id, name)
SELECT
    ('20000000-0000-0000-0000-' || LPAD(g::text, 12, '0'))::uuid,
    'Position ' || g
FROM generate_series(1, 20) AS g;

INSERT INTO employees (
    employee_id,
    first_name,
    last_name,
    middle_name,
    department_id,
    position_id
)
SELECT
    ('30000000-0000-0000-0000-' || LPAD(g::text, 12, '0'))::uuid,
    'FirstName' || g,
    'LastName' || g,
    CASE WHEN g % 10 = 0 THEN NULL ELSE 'MiddleName' || g END,
    ('10000000-0000-0000-0000-' || LPAD((((g - 1) % 20) + 1)::text, 12, '0'))::uuid,
    ('20000000-0000-0000-0000-' || LPAD((((g * 7 - 1) % 20) + 1)::text, 12, '0'))::uuid
FROM generate_series(1, 1000) AS g;

WITH generated AS (
    SELECT
        g,
        (g - 1) / 1000 AS batch,
        ((g - 1) % 1000) + 1 AS assignee_number
    FROM generate_series(1, 1000000) AS g
), dated AS (
    SELECT
        g,
        batch,
        assignee_number,
        CURRENT_TIMESTAMP - (((batch % 365) + 30) * INTERVAL '1 day') AS created_at
    FROM generated
)
INSERT INTO work_requests (
    number,
    created_at,
    author_id,
    assignee_id,
    description,
    due_at,
    status
)
SELECT
    ('40000000-0000-0000-0000-' || LPAD(g::text, 12, '0'))::uuid,
    created_at,
    ('30000000-0000-0000-0000-' || LPAD((((assignee_number + (batch % 999)) % 1000) + 1)::text, 12, '0'))::uuid,
    ('30000000-0000-0000-0000-' || LPAD(assignee_number::text, 12, '0'))::uuid,
    'Performance request ' || g,
    created_at + (((batch % 60) + 1) * INTERVAL '1 day'),
    CASE
        WHEN batch % 10 < 3 THEN 'NEW'
        WHEN batch % 10 < 7 THEN 'IN_PROGRESS'
        ELSE 'COMPLETED'
    END
FROM dated;

COMMIT;

ANALYZE departments;
ANALYZE positions;
ANALYZE employees;
ANALYZE work_requests;
