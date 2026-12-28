package com.murikitechnologies.userAccountsAndAuthentication.services;

import com.murikitechnologies.userAccountsAndAuthentication.dtos.ClientDto;
import com.murikitechnologies.userAccountsAndAuthentication.models.Client;
import com.murikitechnologies.userAccountsAndAuthentication.repositories.ClientRepository;
import com.murikitechnologies.userAccountsAndAuthentication.shared.dto.GenericResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService{

    private final ClientRepository clientRepository;

    @Override
    public ResponseEntity<GenericResponse<ClientDto>> createClient(ClientDto clientCreateRequestDto) {

      //  Client savedClient = clientRepository.save(clientCreateRequestDto.toEntity);
        return  ResponseEntity.ok(null);
    }
}
