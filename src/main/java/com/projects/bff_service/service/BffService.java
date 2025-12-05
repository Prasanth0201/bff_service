package com.projects.bff_service.service;

import com.projects.bff_service.client.CustomerClient;
import com.projects.bff_service.model.AccountNumberRequest;
import com.projects.bff_service.model.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class BffService {

    private final CustomerClient customerClient;

    public BffService(CustomerClient customerClient) {
        this.customerClient = customerClient;
    }

    public String fetchAndCheckEligibility(AccountNumberRequest accountNumberRequest){

        try{
            UserDetails userDetails = customerClient.fetchUserDetails(accountNumberRequest);
        }catch (Exception e){

        }


        return "USER_IS_ELIGIBLE";
    }
}
