
-- ============================================
-- INVENTORY BALANCES
-- ============================================

CREATE TABLE inventory_balances (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    inventory_location_id UUID NOT NULL,
    sku_id UUID NOT NULL,
    batch_number VARCHAR(100) NOT NULL,
    quantity NUMERIC(14,3) NOT NULL DEFAULT 0,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_inventory_balances_location
        FOREIGN KEY (inventory_location_id)
        REFERENCES inventory_locations(id),

    CONSTRAINT fk_inventory_balances_sku
        FOREIGN KEY (sku_id)
        REFERENCES product_skus(id),

    CONSTRAINT uk_inventory_balance_location_sku_batch
        UNIQUE (inventory_location_id, sku_id, batch_number),

    CONSTRAINT chk_inventory_balance_quantity
        CHECK (quantity >= 0)
);

CREATE INDEX idx_inventory_balances_sku
    ON inventory_balances(sku_id);

CREATE INDEX idx_inventory_balances_location
    ON inventory_balances(inventory_location_id);


-- ============================================
-- STOCK MOVEMENTS
-- ============================================

CREATE TABLE stock_movements (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    sku_id UUID NOT NULL,
    inventory_location_id UUID NOT NULL,
    movement_type VARCHAR(30) NOT NULL,
    batch_number VARCHAR(100) NOT NULL,
    quantity NUMERIC(14,3) NOT NULL,
    reference_type VARCHAR(50),
    reference_id UUID,
    notes TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_stock_movements_sku
        FOREIGN KEY (sku_id)
        REFERENCES product_skus(id),

    CONSTRAINT fk_stock_movements_location
        FOREIGN KEY (inventory_location_id)
        REFERENCES inventory_locations(id),

    CONSTRAINT chk_stock_movement_type
        CHECK (
            movement_type IN (
                'OPENING_STOCK',
                'STOCK_IN',
                'STOCK_OUT',
                'TRANSFER_IN',
                'TRANSFER_OUT',
                'RETURN_IN',
                'DAMAGE',
                'EXPIRY',
                'ADJUSTMENT_IN',
                'ADJUSTMENT_OUT'
            )
        ),

    CONSTRAINT chk_stock_movement_quantity
        CHECK (quantity > 0)
);

CREATE INDEX idx_stock_movements_sku
    ON stock_movements(sku_id);

CREATE INDEX idx_stock_movements_location
    ON stock_movements(inventory_location_id);

CREATE INDEX idx_stock_movements_created_at
    ON stock_movements(created_at);
