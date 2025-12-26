package br.com.jcsilva.dao;

import br.com.jcsilva.dao.jpa.IProdutoJpaDAO;
import br.com.jcsilva.domain.Produto;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ProdutoDaoMock implements IProdutoJpaDAO {

    private Map<String, Produto> map;

    public ProdutoDaoMock() {
        this.map = new HashMap<>();
    }

    @Override
    public Produto cadastrar(Produto entity) throws TipoChaveNaoEncontradaException, DAOException {
        // Simula geração de ID
        if (entity.getId() == null) {
            entity.setId(System.currentTimeMillis());
        }
        this.map.put(entity.getCodigo(), entity);
        return entity;
    }

    @Override
    public void excluir(Produto entity) throws DAOException {
        this.map.remove(entity.getCodigo());
    }

    @Override
    public Produto alterar(Produto entity) throws TipoChaveNaoEncontradaException, DAOException {
        Produto produtoExistente = this.map.get(entity.getCodigo());
        if (produtoExistente != null) {
            produtoExistente.setNome(entity.getNome());
            produtoExistente.setDescricao(entity.getDescricao());
            produtoExistente.setValor(entity.getValor());
            produtoExistente.setEstoque(entity.getEstoque());
        }
        return produtoExistente;
    }

    @Override
    public Produto consultar(String codigo) throws DAOException {
        return this.map.get(codigo);
    }

    @Override
    public Collection<Produto> buscarTodos() throws DAOException {
        return this.map.values();
    }
}