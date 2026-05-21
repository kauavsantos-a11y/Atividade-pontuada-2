package com.example.Pontuada2.demo.att.Service;

import com.example.Pontuada2.demo.att.Dto.FornecedorResponseDto;
import com.example.Pontuada2.demo.att.Dto.FuncionarioRequestDto;
import com.example.Pontuada2.demo.att.Model.FornecedorModel;
import com.example.Pontuada2.demo.att.Repository.FornecedorRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FornecedorService {

    private final FornecedorRepository repository;

    // Injeção de dependência via construtor (Boa prática)
    public FornecedorService(FornecedorRepository repository) {
        this.repository = repository;
    }

    // CREATE (Salvar Fornecedor)
    public void salvarFornecedor(FornecedorResponseDto dto) {
        FornecedorModel model = new FornecedorModel();
        model.setNomeFornecedor(dto.getNomeFornecedor());
        model.setEmail(dto.getEmail());
        model.setTelefone(dto.getTelefone());
        repository.save(model);
    }

    // READ (Listar todos)
    public List<FornecedorResponseDto> listarTodos() {
        return repository.findAll()
                .stream()
                .map(this::converterParaResponse)
                .collect(Collectors.toList());
    }

    // READ (Buscar por ID - Opcional / Auxiliar)
    public FornecedorResponseDto buscarPorId(Long id) {
        FornecedorModel model = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fornecedor não encontrado"));
        return converterParaResponse(model);
    }

    // UPDATE (Atualizar)
    public void atualizar(Long id, FuncionarioRequestDto dto) {
        FornecedorModel model = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fornecedor não encontrado"));

        model.setNomeFornecedor(dto.getNomeFornecedor());
        model.setEmail(dto.getEmail());
        model.setTelefone(dto.getTelefone());

        repository.save(model);
    }

    // DELETE (Excluir)
    public void excluir(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Fornecedor não encontrado");
        }
        repository.deleteById(id);
    }

    // Método auxiliar para conversão
    private FornecedorResponseDto converterParaResponse(FornecedorModel model) {
        return new FornecedorResponseDto(
                model.getNomeFornecedor(),
                model.getEmail(),
                model.getCnpj()
        );
    }
}
