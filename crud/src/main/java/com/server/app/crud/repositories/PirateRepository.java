package com.server.app.crud.repositories;

import com.server.app.crud.entities.Pirate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
@EnableJpaRepositories

public interface PirateRepository extends JpaRepository<Pirate, UUID> {
}
