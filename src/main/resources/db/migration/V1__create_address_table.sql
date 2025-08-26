-- V1__create_event_table


 -- Long id, String city,String state, String street,String number
CREATE TABLE addresses (id BIGSERIAL primary key not null, city varchar(100) not null, state varchar(50) not null, street varchar(255) not null, number int not null);