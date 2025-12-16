INSERT INTO train_schedule (train_number, status)
VALUES
    ('IC-743', 'ON_TIME'),
    ('RE-215', 'DELAYED'),
    ('N-101', 'CANCELLED');


INSERT INTO route_stop (train_id, station_name, arrival_time, departure_time, stop_order)
VALUES
    (1, 'Kyiv',        NULL,        '08:00', 1),
    (1, 'Vinnytsia',   '10:00',      '10:10', 2),
    (1, 'Lviv',        '13:30',      NULL,    3);


INSERT INTO route_stop (train_id, station_name, arrival_time, departure_time, stop_order)
VALUES
    (2, 'Kyiv',        NULL,        '09:15', 1),
    (2, 'Fastiv',      '10:00',      '10:05', 2),
    (2, 'Bila Tserkva','10:45',      NULL,    3);


INSERT INTO route_stop (train_id, station_name, arrival_time, departure_time, stop_order)
VALUES
    (3, 'Kharkiv',     NULL,        '22:00', 1),
    (3, 'Poltava',     '00:30',      '00:45', 2),
    (3, 'Kyiv',        '03:30',      NULL,    3);
