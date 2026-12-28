package com.murikitechnologies.userAccountsAndAuthentication.controllers;

import com.murikitechnologies.userAccountsAndAuthentication.dtos.ClientDto;
import com.murikitechnologies.userAccountsAndAuthentication.services.ClientService;
import com.murikitechnologies.userAccountsAndAuthentication.shared.dto.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/clients")
@RequiredArgsConstructor
@ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Operation Succeeded"),
        @ApiResponse(responseCode = "401", description = "You are not authorized to view this resource"),
        @ApiResponse(responseCode = "403", description = "Access to the resource is forbidden"),
        @ApiResponse(responseCode = "404", description = "The resource could not be found"),
        @ApiResponse(responseCode = "500", description = "Internal Server Error")
})
public class ClientController {
    private final ClientService clientService;

    @PostMapping
    @Operation(description = "An API that creates a new client")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<GenericResponse<ClientDto>> createClient(
            @Valid @RequestBody ClientDto request
    ) {
        return clientService.createClient(request);
    }
}
