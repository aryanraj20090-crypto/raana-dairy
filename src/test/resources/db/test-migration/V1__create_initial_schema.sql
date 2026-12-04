-- H2 test-compatible version of the PostgreSQL initial schema.
CREATE TABLE users (
    id UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE roles (
    id UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255),
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE user_roles (
    user_id UUID NOT NULL REFERENCES users(id),
    role_id UUID NOT NULL REFERENCES roles(id),
    PRIMARY KEY (user_id, role_id)
);

CREATE TABLE product_categories (
    id UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description CLOB,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE products (
    id UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
    category_id UUID NOT NULL REFERENCES product_categories(id),
    name VARCHAR(150) NOT NULL,
    description CLOB,
    brand VARCHAR(100),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_products_category_name UNIQUE (category_id, name)
);

CREATE TABLE product_skus (
    id UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
    product_id UUID NOT NULL REFERENCES products(id),
    sku_code VARCHAR(50) NOT NULL UNIQUE,
    variant_name VARCHAR(100) NOT NULL,
    net_quantity NUMERIC(12,3) NOT NULL,
    unit_of_measure VARCHAR(20) NOT NULL,
    selling_price NUMERIC(12,2) NOT NULL,
    shelf_life_days INTEGER,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_sku_net_quantity CHECK (net_quantity > 0),
    CONSTRAINT chk_sku_selling_price CHECK (selling_price >= 0),
    CONSTRAINT chk_sku_shelf_life CHECK (shelf_life_days IS NULL OR shelf_life_days > 0)
);

CREATE INDEX idx_products_category_id ON products(category_id);
CREATE INDEX idx_product_skus_product_id ON product_skus(product_id);

INSERT INTO roles (name, description)
VALUES ('OWNER', 'Raana Dairy business owner');
