package com.sahil.invoice.repository;

import com.sahil.invoice.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClientRepository extends JpaRepository<ClientEntity, Long> {

    public Optional<List<ClientEntity>> findByName(String name);

    public Optional<List<ClientEntity>> findByMobile(String mobile);

    public Optional<List<ClientEntity>> findByEmail(String email);


}
