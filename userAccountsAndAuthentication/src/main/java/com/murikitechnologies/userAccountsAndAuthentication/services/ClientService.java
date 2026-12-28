package com.murikitechnologies.userAccountsAndAuthentication.services;

import com.murikitechnologies.userAccountsAndAuthentication.dtos.ClientDto;
import com.murikitechnologies.userAccountsAndAuthentication.shared.dto.GenericResponse;
import org.springframework.http.ResponseEntity;

public interface ClientService {

    ResponseEntity<GenericResponse<ClientDto>> createClient(ClientDto  clientCreateRequestDto);
}
