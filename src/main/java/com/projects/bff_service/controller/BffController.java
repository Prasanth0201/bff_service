package com.projects.bff_service.controller;

import com.projects.bff_service.model.AccountNumberRequest;
import com.projects.bff_service.service.BffService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



@RestController("/api")
public class BffController {


    private final BffService service;

    public BffController(BffService service) {
        this.service = service;
    }

    @GetMapping(value = "/fetchandCheckEligibiility", consumes = MediaType.APPLICATION_JSON_VALUE,  produces = MediaType.APPLICATION_JSON_VALUE)
    public String fetchandCheckEligibility(@RequestBody AccountNumberRequest accountNumberRequest){

        return service.fetchAndCheckEligibility(accountNumberRequest);
    }
}
