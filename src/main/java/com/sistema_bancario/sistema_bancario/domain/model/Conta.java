package com.sistema_bancario.sistema_bancario.domain.model;

import java.math.BigDecimal;

public class Conta {
    private String id;
    private String nomeTitular;
    private BigDecimal saldo;



    public Conta(String id,String nomeTitular,BigDecimal saldo){
        this.id = id;
        this.nomeTitular = nomeTitular;
        this.saldo=saldo;
        this.validar();
    }

    //REGRA DE NEGOCIO PURA: DEPOSITAR DINHEIRO
    public void depositar(BigDecimal valor){
        if(valor.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Valor do depositar deve ser positivo");
        }
        this.saldo = this.saldo.add(valor);
    }
    // Regra de negócio pura: sacar dinheiro
    public void sacar (BigDecimal valor){
        if(valor.compareTo(BigDecimal.ZERO)<=0){
        throw new IllegalArgumentException("Valor de saque deve ser positivo");
        }
        this.saldo = this.saldo.subtract(valor);
    }

    // Regra de negócio pura: validação de estado

    private void validar(){
        if (saldo == null || saldo.compareTo(BigDecimal.ZERO)<0){
            throw new IllegalArgumentException("Saldo nao pode ser nulo ou negativo");
        }
        if (nomeTitular == null || nomeTitular.trim().isEmpty()){
            throw new IllegalArgumentException("nome do titular é obrigatorio");
        }
    }
    public String getId() {
        return this.id;
    }

    public String getNomeTitular() {
        return this.nomeTitular;
    }

    public BigDecimal getSaldo() {
        return this.saldo;
    }
}
