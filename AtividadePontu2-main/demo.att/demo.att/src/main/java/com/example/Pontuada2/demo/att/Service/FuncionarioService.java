package com.example.Pontuada2.demo.att.Service;

import com.example.Pontuada2.demo.att.Dto.FuncionarioRequestDto;
import com.example.Pontuada2.demo.att.Dto.FuncionarioResponseDto;
import com.example.Pontuada2.demo.att.Model.FuncionarioModel;
import com.example.Pontuada2.demo.att.Repository.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FuncionarioService {

    private final FuncionarioRepository repository;

    // Injeção de dependência via construtor (Boa prática)
    public FuncionarioService(FuncionarioRepository repository) {
        this.repository = repository;
    }

    // READ (Listar todos)
    public List<FuncionarioResponseDto> listarTodos() {
        return repository.findAll()
                .stream()
                .map(funcionario -> new FuncionarioResponseDto(
                        funcionario.getCpf(),
                        funcionario.getSetor(),
                        funcionario.getSalario()))
                .collect(Collectors.toList());
    }

    // CREATE (Salvar Funcionário)
    public void salvarFuncionario(FuncionarioRequestDto dto) {
        FuncionarioModel model = new FuncionarioModel();
        model.setNomeFuncionario(dto.getNomeFuncionario());
        model.setSalario(dto.getSalario());
        model.setSetor(dto.getSetor());
        repository.save(model);
    }

    // UPDATE (Atualizar)
    public void atualizar(Long id, FuncionarioRequestDto dto) {
        FuncionarioModel model = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));

        model.setNomeFuncionario(dto.getNomeFuncionario());
        model.setSalario(dto.getSalario());
        model.setSetor(dto.getSetor());

        repository.save(model);
    }

    // DELETE (Excluir)
    public void excluir(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Funcionário não encontrado");
        }
        repository.deleteById(id);
    }
}
