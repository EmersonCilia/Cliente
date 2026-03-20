package com.emerson.service;

import com.emerson.domain.Cliente;
import com.emerson.repositorio.ClienteRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepositorio repository;

    public ClienteService(ClienteRepositorio repository) {
        this.repository = repository;
    }

    public List<Cliente> listar() {
        return repository.findAll();
    }

    public Cliente buscar(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public Cliente salvar(Cliente cliente) {
        return repository.save(cliente);
    }
}