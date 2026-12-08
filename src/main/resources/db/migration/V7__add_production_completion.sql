ALTER TABLE production_batches
    ADD COLUMN production_status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    ADD COLUMN completed_at TIMESTAMPTZ;

ALTER TABLE production_batches
    ADD CONSTRAINT chk_production_status
        CHECK (production_status IN ('PENDING', 'COMPLETED'));

CREATE INDEX idx_production_batches_production_status
    ON production_batches(production_status);
