INSERT INTO city (display_name) VALUES
                                    ('Kyiv'),
                                    ('Lviv'),
                                    ('Odesa');

INSERT INTO user_profile (first_name, last_name, username, password) VALUES
                                                                         ('Ivan', 'Petrenko', 'ivan.petrenko', '12345'),
                                                                         ('Olena', 'Shevchenko', 'olena.shevchenko', '12345');

INSERT INTO flight (departure_city_id, arrival_city_id, departure_time, arrival_time, flight_number, price) VALUES
                                                                                                                (1, 2, '2026-02-10 10:00:00+02', '2026-02-10 11:30:00+02', 'PS101', 2500.00),
                                                                                                                (2, 3, '2026-02-11 14:00:00+02', '2026-02-11 15:20:00+02', 'PS202', 2700.00);

INSERT INTO ticket (flight_id, user_profile_id, pnr) VALUES
                                                         (1, 1, 'PNR001'),
                                                         (2, 2, 'PNR002');