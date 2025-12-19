-- 1. Extension PostGIS
CREATE EXTENSION IF NOT EXISTS postgis;

-- 2. Table
CREATE TABLE IF NOT EXISTS geocode_cache (
    id SERIAL PRIMARY KEY,
    query_hash VARCHAR(64) UNIQUE NOT NULL,
    address TEXT,
    city VARCHAR(100),
    country VARCHAR(100),
    postal_code VARCHAR(20),
    latitude DOUBLE PRECISION,
    longitude DOUBLE PRECISION,
    formatted_address TEXT,
    source VARCHAR(50),
    hits INTEGER DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_used_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    expires_at TIMESTAMP,
    location GEOGRAPHY(POINT, 4326)
);

-- 3. Index
CREATE INDEX IF NOT EXISTS idx_geocode_location ON geocode_cache USING GIST(location);

-- 4. Suppression du trigger pour éviter les doublons au restart
DROP TRIGGER IF EXISTS trg_update_location ON geocode_cache;

-- 5. Création de la fonction
-- NOTE: On utilise des guillemets simples standard pour éviter le bug du $$
CREATE OR REPLACE FUNCTION update_location_column()
RETURNS TRIGGER AS '
BEGIN
    IF NEW.longitude IS NOT NULL AND NEW.latitude IS NOT NULL THEN
        NEW.location = ST_SetSRID(ST_MakePoint(NEW.longitude, NEW.latitude), 4326)::geography;
    END IF;
    RETURN NEW;
END;
' LANGUAGE plpgsql;

-- 6. Activation du trigger
CREATE TRIGGER trg_update_location
BEFORE INSERT OR UPDATE ON geocode_cache
FOR EACH ROW EXECUTE FUNCTION update_location_column();

CREATE TABLE IF NOT EXISTS geo_zones (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    zone_type VARCHAR(50), -- 'neighborhood', 'delivery_zone', 'city'
    -- 'geometry' permet de stocker des polygones complexes
    boundary GEOMETRY(POLYGON, 4326)
);

CREATE INDEX IF NOT EXISTS idx_geo_zones_boundary ON geo_zones USING GIST(boundary);