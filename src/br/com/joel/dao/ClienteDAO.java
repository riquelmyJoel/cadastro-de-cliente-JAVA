package br.com.joel.dao;

import br.com.joel.domain.Cliente;

import java.util.*;

public class ClienteDAO implements IClienteDAO {

    private Set<Cliente> clientes;

    public ClienteDAO() {
        this.clientes = new HashSet<>();
    }

    @Override
    public Boolean cadastrar(Cliente cliente) {
        return this.clientes.add(cliente);
    }

    @Override
    public void excluir(long cpf) {
        Cliente clienteCadastrado = buscar(cpf);

        if (clienteCadastrado != null) {
            this.clientes.remove(clienteCadastrado);
        }
    }

    @Override
    public Cliente buscar(long cpf) {
        for (Cliente cliente : clientes) {
            if (cliente.getCpf() == cpf) {
                return cliente;
            }
        }
        return null;
    }

    @Override
    public Collection<Cliente> buscarTodos() {
        return this.clientes;
    }

    @Override
    public void editar(Cliente cliente) {
        Cliente clienteCadastrado = buscar(cliente.getCpf());

        if (clienteCadastrado != null) {
            clienteCadastrado.setNome(cliente.getNome());
            clienteCadastrado.setTelefone(cliente.getTelefone());
            clienteCadastrado.setCidade(cliente.getCidade());
            clienteCadastrado.setEstado(cliente.getEstado());
            clienteCadastrado.setEndereco(cliente.getEndereco());
            clienteCadastrado.setNumero(cliente.getNumero());
        }
    }
}
