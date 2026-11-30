package com.josedev.vendasapi.database.repositories;

import com.josedev.vendasapi.database.models.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<ClientEntity, Long> {

}
