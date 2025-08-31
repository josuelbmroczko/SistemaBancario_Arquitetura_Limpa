package com.sistema_bancario.sistema_bancario.domain.repository;

import com.sistema_bancario.sistema_bancario.domain.model.Conta;

import java.util.Optional;

public interface ContaRepository {
    Conta salvar(Conta conta);
    Optional<Conta> buscarPorId(String id);
}
