
-- ============================================
-- WAREHOUSES
-- ============================================

CREATE TABLE warehouses (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(150) NOT NULL,
    code VARCHAR(50) NOT NULL UNIQUE,
    address TEXT,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uk_warehouses_name UNIQUE (name)
);

-- ============================================
-- INVENTORY LOCATIONS
-- ============================================

CREATE TABLE inventory_locations (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    warehouse_id UUID,
    vendor_id UUID,
    location_type VARCHAR(20) NOT NULL,
    name VARCHAR(150) NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_inventory_locations_warehouse
        FOREIGN KEY (warehouse_id)
        REFERENCES warehouses(id),

    CONSTRAINT chk_inventory_location_type
        CHECK (location_type IN ('WAREHOUSE', 'VENDOR')),

    CONSTRAINT chk_inventory_location_owner
        CHECK (
            (location_type = 'WAREHOUSE'
                AND warehouse_id IS NOT NULL
                AND vendor_id IS NULL)
            OR
            (location_type = 'VENDOR'
                AND vendor_id IS NOT NULL
                AND warehouse_id IS NULL)
        )
);

CREATE INDEX idx_inventory_locations_warehouse_id
    ON inventory_locations(warehouse_id);

CREATE INDEX idx_inventory_locations_vendor_id
    ON inventory_locations(vendor_id);
