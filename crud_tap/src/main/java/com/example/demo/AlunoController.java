package com.example.demo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alunos")
@Tag(name = "Gerenciamento de Alunos", description = "Endpoints para criar e listar alunos")
public class AlunoController {

    private final GerenciadorAlunos gerenciadorAlunos;

    // Injeção de dependência do Spring
    public AlunoController(GerenciadorAlunos gerenciadorAlunos) {
        this.gerenciadorAlunos = gerenciadorAlunos;
    }

    @PostMapping
    @Operation(summary = "Inserir novo aluno", description = "Adiciona um novo aluno ao banco de dados MySQL.")
    public String inserirAluno(
            @RequestParam String matricula,
            @RequestParam String nome) {
        gerenciadorAlunos.insercao(matricula, nome);
        return "Aluno inserido com sucesso!";
    }

    @GetMapping
    @Operation(summary = "Listar alunos", description = "Retorna uma lista de todos os alunos cadastrados no banco.")
    public List<Aluno> listarAlunos() {
        return gerenciadorAlunos.resultado();
    }

    @GetMapping("/{matricula}")
    @Operation(summary = "Buscar aluno por matrícula", description = "Retorna os detalhes de um aluno específico.")
    public ResponseEntity<Aluno> buscarAluno(@PathVariable String matricula) {

        Aluno aluno = gerenciadorAlunos.pesquisaPorMatricula(matricula);

        if (aluno != null) {
            return ResponseEntity.ok(aluno);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping
    @Operation(summary = "Deletar aluno", description = "Deleta um aluno por matrícula.")
    public void deletar(
            @RequestParam String matricula) {
        gerenciadorAlunos.deletarAluno(matricula);
    }

    @PutMapping
    @Operation(summary = "Atualizar aluno", description = "Atualiza o nome do aluno por matrícula.")
    public void atualizar(
            @RequestParam String matricula,
            @RequestParam String novoNome) {
        gerenciadorAlunos.updateAluno(matricula, novoNome);
    }
}
