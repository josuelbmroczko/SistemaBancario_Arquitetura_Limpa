package com.sistema_bancario.sistema_bancario.infrastructure.database.repository;

import com.sistema_bancario.sistema_bancario.domain.repository.ContaRepository;
import com.sistema_bancario.sistema_bancario.domain.model.Conta;
import com.sistema_bancario.sistema_bancario.infrastructure.database.entity.ContaEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public class ContaRepositoryAdapter implements ContaRepository {

    private final ContaJpaRepository jpaRepository;

    public ContaRepositoryAdapter(ContaJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Conta salvar(Conta conta) {
        ContaEntity contaEntity = new ContaEntity(
                conta.getId(),
                conta.getNomeTitular(),
                conta.getSaldo()
        );
        jpaRepository.save(contaEntity);
        return conta; // Retorna o modelo de domínio original
    }

    @Override
    public Optional<Conta> buscarPorId(String id) {
        Optional<ContaEntity> contaEntityOptional = jpaRepository.findById(id);

        // Se a entidade for encontrada, mapeia de volta para o modelo de domínio
        if (contaEntityOptional.isPresent()) {
            ContaEntity contaEntity = contaEntityOptional.get();
            Conta conta = new Conta(
                    contaEntity.getId(),
                    contaEntity.getNomeTitular(),
                    contaEntity.getSaldo()
            );
            return Optional.of(conta);
        }

        return Optional.empty();
    }
}