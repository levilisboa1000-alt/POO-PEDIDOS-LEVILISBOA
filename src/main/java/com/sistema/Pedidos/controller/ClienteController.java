package com.sistema.pedidos.controller;

import com.sistema.pedidos.model.Cliente;
import com.sistema.pedidos.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@Tag(name = "Clientes", description = "Gerenciamento de Clientes")
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) { this.clienteService = clienteService; }

    @GetMapping
    @Operation(summary = "Lista todos os clientes")
    public List<Cliente> getAll() { return clienteService.listarTodos(); }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um cliente pelo ID")
    public ResponseEntity<Cliente> getById(@PathVariable Long id) {
        Cliente cliente = clienteService.buscarPorId(id);
        return cliente != null ? ResponseEntity.ok(cliente) : ResponseEntity.notFound().build();
    }

    @PostMapping
    @Operation(summary = "Cadastra um novo cliente")
    public Cliente create(@RequestBody Cliente cliente) { return clienteService.salvar(cliente); }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza os dados de um cliente")
    public ResponseEntity<Cliente> update(@PathVariable Long id, @RequestBody Cliente cliente) {
        Cliente atualizado = clienteService.atualizar(id, cliente);
        return atualizado != null ? ResponseEntity.ok(atualizado) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Exclui um cliente pelo ID")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return clienteService.deletar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}