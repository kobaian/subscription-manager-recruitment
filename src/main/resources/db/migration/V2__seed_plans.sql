insert into plans(id, name, price_cents, billing_period, max_projects)
values
    (gen_random_uuid(), 'FREE', 0, 'MONTHLY', 1),
    (gen_random_uuid(), 'PRO', 2000, 'MONTHLY', 10),
    (gen_random_uuid(), 'ENTERPRISE', 9900, 'MONTHLY', 100),
    (gen_random_uuid(), 'FREE', 0, 'YEARLY', 1),
    (gen_random_uuid(), 'PRO', 20000, 'YEARLY', 10),
    (gen_random_uuid(), 'ENTERPRISE', 99000, 'YEARLY', 100);