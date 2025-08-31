package com.sistema_bancario.sistema_bancario.application.usecase;

import com.sistema_bancario.sistema_bancario.domain.model.Conta;

import java.math.BigDecimal;

public interface CriarContaUseCase {
    Conta executar(String nomeTitular, BigDecimal saldoInicial);

}
