package com.sistema_bancario.sistema_bancario.application.service;

import com.sistema_bancario.sistema_bancario.application.usecase.CriarContaUseCase;
import com.sistema_bancario.sistema_bancario.domain.model.Conta;
import com.sistema_bancario.sistema_bancario.domain.repository.ContaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class CriarContaService implements CriarContaUseCase {
    private final ContaRepository contaRepository;

    public CriarContaService(ContaRepository contaRepository) {
        this.contaRepository = contaRepository;
    }

    @Override
    public Conta executar(String nomeTitular, BigDecimal saldoInicial) {
        Conta novaConta = new Conta(UUID.randomUUID().toString(), nomeTitular, saldoInicial);
        return contaRepository.salvar(novaConta);
    }
}
