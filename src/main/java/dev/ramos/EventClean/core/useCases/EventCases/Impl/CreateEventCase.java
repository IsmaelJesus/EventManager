package dev.ramos.EventClean.core.useCases.EventCases.Impl;

import dev.ramos.EventClean.core.entities.Event;
import dev.ramos.EventClean.core.useCases.EventCases.ICreateEventCase;

public class CreateEventCase implements ICreateEventCase {
    @Override
    public Event execute(Event event) {
        return new Event(event.id(), event.identifier(),event.name(), event.startDate(), event.finishDate(),
                                    event.description(), event.capacity(), event.eventStatus(), event.eventType(),event.address(), event.organizer());
    }
}
