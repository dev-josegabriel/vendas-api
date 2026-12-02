package com.josedev.vendasapi.database.repositories;

import com.josedev.vendasapi.database.models.PaymentFormEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentFormRepository extends JpaRepository<PaymentFormEntity, Long> {

}
