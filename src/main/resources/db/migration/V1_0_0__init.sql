CREATE TABLE IF NOT EXISTS project
(
    id          serial primary key,
    title       varchar(60),
    description text,
    "order"     int
);

CREATE TABLE IF NOT EXISTS service
(
    id             serial primary key,
    name           text unique,
    image_filename text
);

CREATE TABLE IF NOT EXISTS link_project
(
    id         serial primary key,
    link       text,
    project_id bigint,
    service_id bigint,

    CONSTRAINT link_project_id
        FOREIGN KEY (project_id)
            REFERENCES project (id)
            ON DELETE CASCADE
            ON UPDATE CASCADE,

    CONSTRAINT service_project
        FOREIGN KEY (service_id)
            REFERENCES service (id)


);

CREATE TABLE IF NOT EXISTS image
(
    id             serial primary key,
    image_filename text,
    is_cover       boolean default false,
    project_id     bigint,

    CONSTRAINT image_project_id
        FOREIGN KEY (project_id)
            REFERENCES project (id)
            ON DELETE CASCADE
            ON UPDATE CASCADE
);