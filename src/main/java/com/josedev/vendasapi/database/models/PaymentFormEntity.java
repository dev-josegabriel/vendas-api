package com.josedev.vendasapi.database.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "payment_form")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentFormEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;



}
