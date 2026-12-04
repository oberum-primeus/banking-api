--table for monitoring transactions
CREATE TABLE account_transaction (

    id            BIGSERIAL PRIMARY KEY,                                                -- gives every row a unique ID
    account_id    BIGINT         NOT NULL REFERENCES account (id),                      -- foreign key
    type          VARCHAR(20)    NOT NULL CHECK (type IN ('DEPOSIT', 'WITHDRAWAL')),    -- allows only two supported values
    amount        NUMERIC(19, 2) NOT NULL CHECK (amount > 0),                           -- blocks zero and negative numbers in the database
    balance_after NUMERIC(19, 2) NOT NULL,                                              -- records the balance right after the transaction
    created_at    TIMESTAMPTZ    NOT NULL DEFAULT now()                                 -- stores when the transaction was made
);

CREATE INDEX idx_account_transaction_account_created
    ON account_transaction (account_id, created_at DESC);