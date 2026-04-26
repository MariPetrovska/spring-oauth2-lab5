CREATE TABLE city (
                      city_id BIGSERIAL PRIMARY KEY,
                      display_name VARCHAR(255) NOT NULL,
                      created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE user_profile (
                              user_profile_id BIGSERIAL PRIMARY KEY,
                              first_name VARCHAR(255) NOT NULL,
                              last_name VARCHAR(255) NOT NULL,
                              username VARCHAR(255) NOT NULL UNIQUE,
                              password VARCHAR(255) NOT NULL,
                              created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE flight (
                        flight_id BIGSERIAL PRIMARY KEY,
                        departure_city_id BIGINT NOT NULL REFERENCES city(city_id),
                        arrival_city_id BIGINT NOT NULL REFERENCES city(city_id),
                        departure_time TIMESTAMPTZ NOT NULL,
                        arrival_time TIMESTAMPTZ NOT NULL,
                        flight_number VARCHAR(100) NOT NULL UNIQUE,
                        price NUMERIC(10,2) NOT NULL,
                        created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE ticket (
                        ticket_id BIGSERIAL PRIMARY KEY,
                        flight_id BIGINT NOT NULL REFERENCES flight(flight_id),
                        user_profile_id BIGINT NOT NULL REFERENCES user_profile(user_profile_id),
                        pnr VARCHAR(100) NOT NULL UNIQUE,
                        created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);