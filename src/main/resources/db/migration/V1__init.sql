CREATE TABLE account (
                         id             BIGSERIAL PRIMARY KEY,
                         account_number VARCHAR(20)    NOT NULL UNIQUE,
                         owner_name     VARCHAR(100)   NOT NULL,
                         balance        NUMERIC(19, 2) NOT NULL DEFAULT 0 CHECK (balance >= 0),
                         currency       VARCHAR(3)     NOT NULL DEFAULT 'PHP',
                         status         VARCHAR(20)    NOT NULL DEFAULT 'ACTIVE',
                         version        BIGINT         NOT NULL DEFAULT 0,
                         created_at     TIMESTAMPTZ    NOT NULL DEFAULT now()
);