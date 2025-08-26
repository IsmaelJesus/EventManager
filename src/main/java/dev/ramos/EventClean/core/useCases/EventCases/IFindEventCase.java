package dev.ramos.EventClean.core.useCases.EventCases;

import dev.ramos.EventClean.core.entities.Event;

public interface IFindEventCase {
    public Event execute(String identifier);
}
