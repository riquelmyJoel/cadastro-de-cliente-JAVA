package br.com.joel.dao;

import br.com.joel.domain.Cliente;

import java.util.Collection;

public interface IClienteDAO {

    public Boolean cadastrar(Cliente cliente);
    public void excluir (long cpf);
    public Cliente buscar (long cpf);
    public Collection<Cliente> buscarTodos();
    public void editar (Cliente cliente);
}
