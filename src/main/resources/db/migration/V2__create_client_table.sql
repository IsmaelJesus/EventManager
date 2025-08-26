-- V1__create_client_table

-- UUID client, String name, String surname, String cpf, String phone

CREATE  TABLE clients (id uuid primary key not null , nome varchar (20) not null, surname varchar(20) not null, cpf varchar(15) not null, phone varchar(11));

