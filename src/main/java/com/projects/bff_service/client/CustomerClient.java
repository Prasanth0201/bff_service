package com.projects.bff_service.client;

import com.projects.bff_service.configuration.FeignClientConfig;
import com.projects.bff_service.model.AccountNumberRequest;
import com.projects.bff_service.model.UserDetails;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "customer-service",
        url = "https://.www.example.com",
        configuration = FeignClientConfig.class
)
public interface  CustomerClient {
        @PostMapping(value = "/fetchAccountDetails/", consumes = MediaType.APPLICATION_JSON_VALUE)
        UserDetails fetchUserDetails(@RequestBody AccountNumberRequest request);


}
