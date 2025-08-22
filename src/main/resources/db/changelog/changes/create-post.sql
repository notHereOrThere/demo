--liquibase formatted sql
--changeset ikorkmazov:create_post
CREATE TABLE post(
    id BIGSERIAL primary key,
    post_name VARCHAR,
    post_text VARCHAR
)