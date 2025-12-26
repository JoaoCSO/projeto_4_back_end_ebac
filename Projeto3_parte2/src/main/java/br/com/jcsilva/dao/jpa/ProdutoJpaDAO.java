package br.com.jcsilva.dao.jpa;

import br.com.jcsilva.domain.Produto;

public class ProdutoJpaDAO extends GenericJpaDAO<Produto, String> implements IProdutoJpaDAO {

    public ProdutoJpaDAO() {
        super();
    }

    @Override
    protected Class<Produto> getTipoClasse() {
        return Produto.class;
    }

    @Override
    protected String getNomeCampoChave() {
        return "codigo";
    }
}