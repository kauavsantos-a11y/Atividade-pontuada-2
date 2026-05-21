package com.example.Pontuada2.demo.att.Service;

import com.example.Pontuada2.demo.att.dto.ClienteRequestDto;
import com.example.Pontuada2.demo.att.dto.ClienteResponseDto;
import com.example.Pontuada2.demo.att.model.ClienteModel;
import com.example.Pontuada2.demo.att.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    // Injeção de dependência via construtor (Boa prática)
    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    // READ (Listar todos)
    public List<ClienteResponseDto> listartodos() {
        return repository.findAll()
                .stream()
                .map(cliente -> new ClienteResponseDto(
                        cliente.getNomeCliente(),
                        cliente.getEmail(),
                        cliente.getDatadenascimento()))
                .collect(Collectors.toList());
    }

    // CREATE (Salvar Cliente)
    public void salvarCliente(ClienteRequestDto dto) {
        ClienteModel model = new ClienteModel();
        model.setNomeCliente(dto.getNomeCliente());
        model.setEmail(dto.getEmail());
        model.setCpf(dto.getCpf());
        repository.save(model);
    }

    // UPDATE (Atualizar)
    public void atualizar(Long id, ClienteRequestDto dto) {
        ClienteModel model = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        model.setNomeCliente(dto.getNomeCliente());
        model.setEmail(dto.getEmail());
        model.setCpf(dto.getCpf());

        repository.save(model);
    }

    // DELETE (Excluir)
    public void excluir(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Cliente não encontrado");
        }
        repository.deleteById(id);
    }
}
