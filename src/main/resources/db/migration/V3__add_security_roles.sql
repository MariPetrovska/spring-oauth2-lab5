CREATE TABLE roles (
                       id BIGSERIAL PRIMARY KEY,
                       name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE users_roles (
                             user_id BIGINT NOT NULL,
                             role_id BIGINT NOT NULL,
                             PRIMARY KEY (user_id, role_id),
                             CONSTRAINT fk_users_roles_user
                                 FOREIGN KEY (user_id)
                                     REFERENCES user_profile(user_profile_id),
                             CONSTRAINT fk_users_roles_role
                                 FOREIGN KEY (role_id)
                                     REFERENCES roles(id)
);

INSERT INTO roles (name) VALUES
                             ('ROLE_ADMIN'),
                             ('ROLE_USER');

INSERT INTO users_roles (user_id, role_id) VALUES
                                               (1, 1),
                                               (2, 2);