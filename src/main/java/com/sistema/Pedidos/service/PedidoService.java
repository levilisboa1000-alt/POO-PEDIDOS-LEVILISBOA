package com.sistema.pedidos.service;

import com.sistema.pedidos.model.Pedido;
import com.sistema.pedidos.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public List<Pedido> listarTodos() { return pedidoRepository.findAll(); }
    public Pedido buscarPorId(Long id) { return pedidoRepository.findById(id).orElse(null); }
    public Pedido salvar(Pedido pedido) { return pedidoRepository.save(pedido); }

    public Pedido atualizar(Long id, Pedido atualizado) {
        Pedido existente = buscarPorId(id);
        if (existente != null) {
            existente.setCliente(atualizado.getCliente());
            existente.setProdutos(atualizado.getProdutos());
            return pedidoRepository.save(existente);
        }
        return null;
    }

    public boolean deletar(Long id) {
        if (pedidoRepository.existsById(id)) {
            pedidoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}