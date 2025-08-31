package com.sistema_bancario.sistema_bancario.infrastructure.database.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name="contas")
public class ContaEntity {
    @Id
    private String id;
    private String nomeTitular;
    private BigDecimal saldo;

    public ContaEntity() {
    }


    public ContaEntity(String id, String nomeTitular, BigDecimal saldo) {
        this.id = id;
        this.nomeTitular = nomeTitular;
        this.saldo = saldo;
    }


    public String getId() {
        return id;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }
}