-- V1__create_event_table

-- Long id, String identifier, String name, LocalDateTime eventStartDate, LocalDateTime eventFinishDate, String description,
--                      int capacity, EventStatusEnum eventStatus, EventTypeEnum eventType, Address local, Client client

CREATE  TABLE  events (id BIGSERIAL primary key not null, name varchar (30) not null, start_date timestamp not null, finish_date timestamp not null,
                        description TEXT, capacity BIGINT not null, event_status eventStatusEnum not null, event_type eventTypeEnum not null, address_id BIGINT not null, client_id uuid not null );

ALTER TABLE events ADD CONSTRAINT fk_address_event_id FOREIGN KEY (address_id) REFERENCES addresses(id) ON DELETE CASCADE ON UPDATE CASCADE;
ALTER TABLE events ADD CONSTRAINT fk_client_event_id FOREIGN KEY  (client_id) REFERENCES clients(id) ON DELETE CASCADE ON UPDATE CASCADE;