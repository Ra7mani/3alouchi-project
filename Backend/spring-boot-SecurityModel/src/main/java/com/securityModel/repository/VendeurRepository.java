package com.securityModel.repository;

import com.securityModel.models.Vendeur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendeurRepository extends JpaRepository<Vendeur , Long> {
}
