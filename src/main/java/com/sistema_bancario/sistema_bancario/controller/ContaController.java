package com.sistema_bancario.sistema_bancario.controller;


import com.sistema_bancario.sistema_bancario.application.usecase.CriarContaUseCase;
import com.sistema_bancario.sistema_bancario.controller.dto.CriarContaRequest;
import com.sistema_bancario.sistema_bancario.domain.model.Conta;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin; // 1. Importe a anotação
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contas")
@CrossOrigin(origins = "*") // 2. Adicione esta linha para permitir requisições de qualquer origem
public class ContaController {
    private final CriarContaUseCase criarContaUseCase;

    public ContaController(CriarContaUseCase criarContaUseCase) {
        this.criarContaUseCase = criarContaUseCase;
    }

    @PostMapping
    public ResponseEntity<Conta> criarConta(@RequestBody CriarContaRequest request) {
        // Validação básica para evitar erros com dados nulos vindos do front-end
        if (request.getNomeTitular() == null || request.getNomeTitular().trim().isEmpty() || request.getSaldoInicial() == null) {
            // Retorna um erro 400 Bad Request se os dados forem inválidos
            return ResponseEntity.badRequest().build();
        }

        Conta novaConta = criarContaUseCase.executar(
                request.getNomeTitular(),
                request.getSaldoInicial()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(novaConta);
    }
}
