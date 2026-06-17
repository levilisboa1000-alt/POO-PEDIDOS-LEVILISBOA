package com.sistema.pedidos.service;

import com.sistema.pedidos.model.Cliente;
import com.sistema.pedidos.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> listarTodos() { return clienteRepository.findAll(); }
    public Cliente buscarPorId(Long id) { return clienteRepository.findById(id).orElse(null); }
    public Cliente salvar(Cliente cliente) { return clienteRepository.save(cliente); }
    
    public Cliente atualizar(Long id, Cliente atualizado) {
        Cliente existente = buscarPorId(id);
        if (existente != null) {
            existente.setNome(atualizado.getNome());
            existente.setEmail(atualizado.getEmail());
            existente.setTelefone(atualizado.getTelefone());
            return clienteRepository.save(existente);
        }
        return null;
    }

    public boolean deletar(Long id) {
        if (clienteRepository.existsById(id)) {
            clienteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}