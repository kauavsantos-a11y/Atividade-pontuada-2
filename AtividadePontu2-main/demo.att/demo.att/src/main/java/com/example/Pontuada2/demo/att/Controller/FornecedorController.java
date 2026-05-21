package com.example.Pontuada2.demo.att.controller;

import com.example.Pontuada2.demo.att.Dto.FornecedorRequestdto;
import com.example.Pontuada2.demo.att.Dto.FornecedorResponseDto;
import com.example.Pontuada2.demo.att.Service.FornecedorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/fornecedores")
public class FornecedorController {

    private final FornecedorService service;

    public FornecedorController(FornecedorService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<FornecedorResponseDto>> listar() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(service.listarTodos());
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> salvar(@Valid @RequestBody FornecedorRequestdto dto) {
        service.salvarFornecedor(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("Mensagem", "Fornecedor cadastrado com sucesso"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> atualizar(@PathVariable Long id, @RequestBody @Valid FornecedorRequestdto dto) {
        service.atualizar(id, dto);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem", "Fornecedor atualizado com sucesso"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem", "Fornecedor excluído com sucesso"));
    }
}
