package dev.ramos.EventClean.infra.controller;

import dev.ramos.EventClean.infra.dtos.AddressDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/address/")
public class AddressController {

    @PostMapping("createAddress")
    public AddressDto createAddress(@RequestBody AddressDto addressDto){
        return addressDto;
    }
}
