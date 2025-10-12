CREATE TABLE media
(
    id            BIGINT AUTO_INCREMENT NOT NULL,
    title         VARCHAR(255)          NOT NULL,
    type          VARCHAR(255)          NOT NULL,
    genre         VARCHAR(255)          NOT NULL,
    `description` TEXT                  NULL,
    CONSTRAINT pk_media PRIMARY KEY (id)
);

CREATE TABLE recommendation_media
(
    media_id          BIGINT NOT NULL,
    recommendation_id BIGINT NOT NULL
);

CREATE TABLE recommendations
(
    id      BIGINT AUTO_INCREMENT NOT NULL,
    user_id BIGINT                NOT NULL,
    CONSTRAINT pk_recommendations PRIMARY KEY (id)
);

CREATE TABLE reviews
(
    id       BIGINT AUTO_INCREMENT NOT NULL,
    rating   DOUBLE                NOT NULL,
    comment  TEXT                  NULL,
    user_id  BIGINT                NOT NULL,
    media_id BIGINT                NOT NULL,
    CONSTRAINT pk_reviews PRIMARY KEY (id)
);

CREATE TABLE users
(
    id       BIGINT AUTO_INCREMENT NOT NULL,
    username VARCHAR(255)          NOT NULL,
    email    VARCHAR(255)          NOT NULL,
    password VARCHAR(255)          NOT NULL,
    CONSTRAINT pk_users PRIMARY KEY (id)
);

ALTER TABLE users
    ADD CONSTRAINT uc_users_email UNIQUE (email);

ALTER TABLE users
    ADD CONSTRAINT uc_users_username UNIQUE (username);

ALTER TABLE recommendation_media
    ADD CONSTRAINT fk_recmed_on_media FOREIGN KEY (media_id) REFERENCES media (id);

ALTER TABLE recommendation_media
    ADD CONSTRAINT fk_recmed_on_recommendation FOREIGN KEY (recommendation_id) REFERENCES recommendations (id);