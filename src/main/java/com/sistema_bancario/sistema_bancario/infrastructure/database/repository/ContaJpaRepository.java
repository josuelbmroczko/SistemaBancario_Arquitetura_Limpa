package com.sistema_bancario.sistema_bancario.infrastructure.database.repository;

import com.sistema_bancario.sistema_bancario.infrastructure.database.entity.ContaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContaJpaRepository extends JpaRepository<ContaEntity,String> { }
