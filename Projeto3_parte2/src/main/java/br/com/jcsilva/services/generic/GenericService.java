package br.com.jcsilva.services.generic;

import br.com.jcsilva.dao.IPersistente;
import br.com.jcsilva.dao.jpa.IGenericJpaDAO;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;

import java.io.Serializable;
import java.util.Collection;

public abstract class GenericService<T extends IPersistente, E extends Serializable>
        implements IGenericService<T, E> {

    protected IGenericJpaDAO<T, E> dao;

    public GenericService(IGenericJpaDAO<T, E> dao) {
        this.dao = dao;
    }

    @Override
    public T cadastrar(T entity) throws TipoChaveNaoEncontradaException, DAOException {
        return this.dao.cadastrar(entity);
    }

    @Override
    public void excluir(T entity) throws DAOException {
        this.dao.excluir(entity);
    }

    @Override
    public T alterar(T entity) throws TipoChaveNaoEncontradaException, DAOException {
        return this.dao.alterar(entity);
    }

    @Override
    public T consultar(E valor) throws DAOException {
        return this.dao.consultar(valor);
    }

    @Override
    public Collection<T> buscarTodos() throws DAOException {
        return this.dao.buscarTodos();
    }
}