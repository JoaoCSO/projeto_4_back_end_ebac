package br.com.jcsilva.services.generic;

import br.com.jcsilva.dao.IPersistente;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;

import java.io.Serializable;
import java.util.Collection;

public interface IGenericService<T extends IPersistente, E extends Serializable> {

    /**
     * Método para cadastrar novos registros no banco de dados
     */
    T cadastrar(T entity) throws TipoChaveNaoEncontradaException, DAOException;

    /**
     * Método para excluir um registro do banco de dados
     */
    void excluir(T entity) throws DAOException;

    /**
     * Método para alterar um registro no banco de dados
     */
    T alterar(T entity) throws TipoChaveNaoEncontradaException, DAOException;

    /**
     * Método para consultar um registro no banco de dados
     */
    T consultar(E valor) throws DAOException;

    /**
     * Método que retorna todos os registros do banco de dados
     */
    Collection<T> buscarTodos() throws DAOException;
}