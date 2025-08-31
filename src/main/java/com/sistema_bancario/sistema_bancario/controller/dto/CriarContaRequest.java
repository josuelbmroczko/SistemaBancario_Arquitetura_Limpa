package com.sistema_bancario.sistema_bancario.controller.dto;

import java.math.BigDecimal;

public class CriarContaRequest {
    private String nomeTitular;
    private BigDecimal saldoInicial;

    // Getters - Para ler os valores dos atributos
    public String getNomeTitular() {
        return nomeTitular;
    }

    public BigDecimal getSaldoInicial() {
        return saldoInicial;
    }

    // Setters - Para definir os valores dos atributos
    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public void setSaldoInicial(BigDecimal saldoInicial) {
        this.saldoInicial = saldoInicial;
    }
}