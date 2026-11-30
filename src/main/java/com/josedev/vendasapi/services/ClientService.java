package com.josedev.vendasapi.services;

import com.josedev.vendasapi.database.models.ClientEntity;
import com.josedev.vendasapi.database.repositories.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientEntity save(ClientEntity client) {
        return clientRepository.save(client);
    }

    public List<ClientEntity> findAll() {
        return clientRepository.findAll();
    }

}
