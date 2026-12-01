package com.josedev.vendasapi.database.repositories;

import com.josedev.vendasapi.database.models.ClientEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientRepository extends JpaRepository<ClientEntity, Long> {

    List<ClientEntity> findByNameContainingIgnoreCase(String name);
    Page<ClientEntity> findByNameContainingIgnoreCase(String name, Pageable pageable);

}
