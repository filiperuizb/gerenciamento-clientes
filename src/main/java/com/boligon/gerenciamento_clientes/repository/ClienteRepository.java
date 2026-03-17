package com.boligon.gerenciamento_clientes.repository;

import com.boligon.gerenciamento_clientes.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Long> {
}
