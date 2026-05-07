create extension if not exists pgcrypto;

create table users (
                       id uuid primary key,
                       email varchar(320) not null unique,
                       password_hash varchar(100) not null,
                       role varchar(30) not null,
                       created_at timestamptz not null default now()
);

create table plans (
                       id uuid primary key,
                       name varchar(30) not null,
                       price_cents bigint not null,
                       billing_period varchar(20) not null,
                       max_projects int not null,
                       created_at timestamptz not null default now(),
                       unique (name, billing_period)
);

create table subscriptions (
                               id uuid primary key,
                               user_id uuid not null references users(id),
                               plan_id uuid not null references plans(id),
                               status varchar(20) not null,
                               start_date date not null,
                               end_date date not null,
                               created_at timestamptz not null default now()
);

create index idx_subscriptions_user_id on subscriptions(user_id);
create index idx_subscriptions_status on subscriptions(status);

/*
  Enforce "one ACTIVE subscription at a time" at the DB level too.
  This complements (not replaces) the domain policy check.
*/
create unique index ux_subscriptions_one_active_per_user
    on subscriptions(user_id)
    where status = 'ACTIVE';

create table payments (
                          id uuid primary key,
                          subscription_id uuid not null references subscriptions(id),
                          amount_cents bigint not null,
                          status varchar(20) not null,
                          created_at timestamptz not null default now()
);

create index idx_payments_subscription_id on payments(subscription_id);