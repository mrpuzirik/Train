CREATE TABLE IF NOT EXISTS train_schedule (
                                              id INTEGER PRIMARY KEY AUTOINCREMENT,
                                              train_number TEXT NOT NULL UNIQUE,
                                              status TEXT NOT NULL
);


CREATE TABLE IF NOT EXISTS route_stop (
                                          id INTEGER PRIMARY KEY AUTOINCREMENT,
                                          train_id INTEGER NOT NULL,
                                          station_name TEXT NOT NULL,
                                          arrival_time TEXT,
                                          departure_time TEXT,
                                          stop_order INTEGER NOT NULL,

                                          CONSTRAINT fk_route_stop_train
                                          FOREIGN KEY (train_id)
    REFERENCES train_schedule(id)
    ON DELETE CASCADE
    );


CREATE INDEX IF NOT EXISTS idx_route_stop_train
    ON route_stop(train_id);

CREATE INDEX IF NOT EXISTS idx_route_stop_station
    ON route_stop(station_name);
