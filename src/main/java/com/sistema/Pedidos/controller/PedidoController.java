package com.sistema.pedidos.controller;

import com.sistema.pedidos.model.Pedido;
import com.sistema.pedidos.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@Tag(name = "Pedidos", description = "Gerenciamento de Pedidos")
public class PedidoController {
    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) { this.pedidoService = pedidoService; }

    @GetMapping
    @Operation(summary = "Lista todos os pedidos")
    public List<Pedido> getAll() { return pedidoService.listarTodos(); }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um pedido pelo ID")
    public ResponseEntity<Pedido> getById(@PathVariable Long id) {
        Pedido pedido = pedidoService.buscarPorId(id);
        return pedido != null ? ResponseEntity.ok(pedido) : ResponseEntity.notFound().build();
    }

    @PostMapping
    @Operation(summary = "Cria um novo pedido")
    public Pedido create(@RequestBody Pedido pedido) { return pedidoService.salvar(pedido); }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um pedido")
    public ResponseEntity<Pedido> update(@PathVariable Long id, @RequestBody Pedido pedido) {
        Pedido atualizado = pedidoService.atualizar(id, pedido);
        return atualizado != null ? ResponseEntity.ok(atualizado) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Cancela/Exclui um pedido")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return pedidoService.deletar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}