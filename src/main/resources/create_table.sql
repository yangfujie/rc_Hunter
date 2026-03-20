CREATE TABLE vendors (
                         id VARCHAR PRIMARY KEY,
                         url TEXT NOT NULL,
                         headers JSONB,
                         body_template TEXT,
                         timeout_ms INT DEFAULT 5000
);

CREATE TABLE tasks (
                       id SERIAL PRIMARY KEY,
                       vendor_id VARCHAR REFERENCES vendors(id),
                       payload JSONB,
                       status VARCHAR NOT NULL, -- pending, processing, success, failed
                       retry_count INT DEFAULT 0,
                       max_retries INT DEFAULT 3,
                       next_retry_time TIMESTAMP,
                       created_at TIMESTAMP DEFAULT NOW(),
                       updated_at TIMESTAMP DEFAULT NOW()
);