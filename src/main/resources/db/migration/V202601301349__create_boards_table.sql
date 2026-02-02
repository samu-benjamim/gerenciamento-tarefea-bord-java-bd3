CREATE TABLE boards(
    id BIGINT not null auto_increment,
    name VARCHAR(80) not null,
    PRIMARY KEY (id)
)engine=InnoDB default charset=utf8;