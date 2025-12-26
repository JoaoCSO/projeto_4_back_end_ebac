package br.com.jcsilva.dao;

import br.com.jcsilva.dao.jpa.IClienteJpaDAO;
import br.com.jcsilva.domain.Cliente;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ClienteDaoMock implements IClienteJpaDAO {

    private Map<Long, Cliente> map;

    public ClienteDaoMock() {
        this.map = new HashMap<>();
    }

    @Override
    public Cliente cadastrar(Cliente entity) throws TipoChaveNaoEncontradaException, DAOException {
        // Simula geração de ID
        if (entity.getId() == null) {
            entity.setId(System.currentTimeMillis());
        }
        this.map.put(entity.getCpf(), entity);
        return entity;
    }

    @Override
    public void excluir(Cliente entity) throws DAOException {
        this.map.remove(entity.getCpf());
    }

    @Override
    public Cliente alterar(Cliente entity) throws TipoChaveNaoEncontradaException, DAOException {
        Cliente clienteExistente = this.map.get(entity.getCpf());
        if (clienteExistente != null) {
            clienteExistente.setNome(entity.getNome());
            clienteExistente.setTel(entity.getTel());
            clienteExistente.setEnd(entity.getEnd());
            clienteExistente.setNumero(entity.getNumero());
            clienteExistente.setCidade(entity.getCidade());
            clienteExistente.setEstado(entity.getEstado());
            clienteExistente.setEmail(entity.getEmail());
        }
        return clienteExistente;
    }

    @Override
    public Cliente consultar(Long cpf) throws DAOException {
        return this.map.get(cpf);
    }

    @Override
    public Collection<Cliente> buscarTodos() throws DAOException {
        return this.map.values();
    }
}