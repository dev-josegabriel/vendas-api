package com.josedev.vendasapi.services;

import com.josedev.vendasapi.database.models.ClientEntity;
import com.josedev.vendasapi.database.repositories.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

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

    public List<ClientEntity> findByName(String name) {
        return clientRepository.findByNameContainingIgnoreCase(name);
    }

    public Page<ClientEntity> findByPage(String name, Pageable pageable) {
        return clientRepository.findByNameContainingIgnoreCase(name, pageable);
    }

    public void deleteById(Long id) {
        clientRepository.deleteById(id);
    }

    public ClientEntity findById(Long id) {
        return clientRepository.findById(id).orElse(null);
    }

    public ClientEntity update(Long id, ClientEntity client) {
        ClientEntity clientExisting = findById(id);

        if (clientExisting == null) {
            return null;
        }

        client.setId(clientExisting.getId());
        return save(client);

    }

}
