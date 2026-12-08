CREATE TABLE production_batches (
                                    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

                                    sku_id UUID NOT NULL
                                        REFERENCES product_skus(id),

                                    batch_number VARCHAR(100) NOT NULL UNIQUE,

                                    manufacturing_date DATE NOT NULL,

                                    expiry_date DATE NOT NULL,

                                    quantity_produced NUMERIC(14, 3) NOT NULL,

                                    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',

                                    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

                                    CONSTRAINT chk_batch_quantity_positive
                                        CHECK (quantity_produced > 0),

                                    CONSTRAINT chk_batch_expiry_date
                                        CHECK (expiry_date >= manufacturing_date),

                                    CONSTRAINT chk_batch_status
                                        CHECK (status IN ('ACTIVE', 'EXPIRED', 'BLOCKED'))
);

CREATE INDEX idx_production_batches_sku
    ON production_batches(sku_id);

CREATE INDEX idx_production_batches_expiry
    ON production_batches(expiry_date);