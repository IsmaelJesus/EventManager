package dev.ramos.EventClean.core.useCases.EventCases;

import dev.ramos.EventClean.core.entities.Address;
import dev.ramos.EventClean.core.entities.Organizer;
import dev.ramos.EventClean.core.entities.Event;

public interface ICreateEventCase {
    public Event execute(Event event);
}
