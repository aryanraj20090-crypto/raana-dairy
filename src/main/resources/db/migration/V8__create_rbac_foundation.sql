ALTER TABLE users
    ADD COLUMN account_type VARCHAR(20),
    ADD COLUMN status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    ADD COLUMN last_login_at TIMESTAMPTZ;

UPDATE users
SET account_type = 'OWNER'
WHERE EXISTS (
    SELECT 1
    FROM user_roles ur
    JOIN roles r ON r.id = ur.role_id
    WHERE ur.user_id = users.id
      AND r.name = 'OWNER'
);

ALTER TABLE users
    ADD CONSTRAINT chk_users_account_type
        CHECK (account_type IS NULL OR account_type IN ('OWNER', 'EMPLOYEE', 'VENDOR')),
    ADD CONSTRAINT chk_users_status
        CHECK (status IN ('PENDING', 'ACTIVE', 'SUSPENDED', 'DEACTIVATED'));

CREATE TABLE permissions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    code VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(255),
    module VARCHAR(50) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE role_permissions (
    role_id UUID NOT NULL REFERENCES roles(id),
    permission_id UUID NOT NULL REFERENCES permissions(id),
    PRIMARY KEY (role_id, permission_id)
);

INSERT INTO roles (name, description)
VALUES
    ('EMPLOYEE', 'Raana Dairy employee'),
    ('VENDOR', 'Approved Raana Dairy vendor')
ON CONFLICT (name) DO NOTHING;

INSERT INTO permissions (code, description, module)
VALUES
    ('EMPLOYEE_MANAGE', 'Create, update and deactivate employees', 'IDENTITY'),
    ('ROLE_ASSIGN', 'Assign roles and permissions', 'IDENTITY'),
    ('VENDOR_APPROVE', 'Approve or reject vendor applications', 'VENDOR'),
    ('INVENTORY_READ', 'View warehouse and vendor inventory', 'INVENTORY'),
    ('DISPATCH_CREATE', 'Create inventory dispatches', 'INVENTORY'),
    ('STOCK_ADJUSTMENT_APPROVE', 'Approve stock adjustments', 'INVENTORY'),
    ('SALES_APPROVE', 'Approve or reject vendor sales', 'SALES'),
    ('PAYMENT_RECONCILE', 'Reconcile verified payments', 'FINANCE')
ON CONFLICT (code) DO NOTHING;

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r
CROSS JOIN permissions p
WHERE r.name = 'OWNER'
ON CONFLICT DO NOTHING;

CREATE INDEX idx_user_roles_role_id ON user_roles(role_id);
CREATE INDEX idx_role_permissions_permission_id
    ON role_permissions(permission_id);
