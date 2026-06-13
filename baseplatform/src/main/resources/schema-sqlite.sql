CREATE TABLE IF NOT EXISTS drone_info (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    sn TEXT NOT NULL UNIQUE,
    name TEXT NOT NULL,
    model TEXT NOT NULL,
    manufacturer TEXT NOT NULL,
    max_takeoff_weight NUMERIC(10,2),
    max_payload NUMERIC(10,2),
    max_flight_time INTEGER,
    max_range NUMERIC(10,2),
    max_speed NUMERIC(10,2),
    battery_health INTEGER,
    status TEXT NOT NULL DEFAULT 'IDLE',
    ai_generated_spec TEXT,
    created_at TEXT NOT NULL,
    updated_at TEXT NOT NULL,
    deleted INTEGER NOT NULL DEFAULT 0
);
