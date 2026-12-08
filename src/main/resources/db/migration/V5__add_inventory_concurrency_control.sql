ALTER TABLE inventory_balances
ADD COLUMN version BIGINT NOT NULL DEFAULT 0;

CREATE INDEX idx_inventory_balances_location_sku
ON inventory_balances (inventory_location_id, sku_id);
