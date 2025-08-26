package dev.ramos.EventClean.infra.controller;

import dev.ramos.EventClean.core.entities.Event;
import dev.ramos.EventClean.core.useCases.EventCases.ICreateEventCase;
import dev.ramos.EventClean.infra.dtos.EventDto;
import dev.ramos.EventClean.infra.mapper.EventMapper;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/event/")
public class EventController {

    private final ICreateEventCase iCreateEventCase;
    private final EventMapper eventMapper;

    public EventController(ICreateEventCase iCreateEventCase, EventMapper eventMapper){
        this.iCreateEventCase = iCreateEventCase;
        this.eventMapper = eventMapper;
    }

    @PostMapping("createEvent")
    public EventDto criarEvento(@RequestBody EventDto event){
       /*  AddressEntity address = addressRepository.findById(event.address_id()).orElseThrow(() -> new RuntimeException("Endereço não encontrado !") );
         ClientEntity client = clientRepository.findById(event.client_id()).orElseThrow(() -> new RuntimeException("Cliente não encontrado !"));; */

        Event newEvent = iCreateEventCase.execute(eventMapper.fromRecord(event));
        return eventMapper.toRecord(newEvent);
    }
}
