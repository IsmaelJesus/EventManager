package dev.ramos.EventClean.infra.controller;

import dev.ramos.EventClean.infra.dtos.OrganizerDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/organizer/")
public class OrganizerController {

    @PostMapping("createOrganizer")
    public String create(@RequestBody OrganizerDto client){
        return client.name();
    }
}
