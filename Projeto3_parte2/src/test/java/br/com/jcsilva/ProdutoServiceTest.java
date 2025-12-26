package br.com.jcsilva;

import br.com.jcsilva.dao.ProdutoDaoMock;
import br.com.jcsilva.dao.jpa.IProdutoJpaDAO;
import br.com.jcsilva.domain.Produto;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;
import br.com.jcsilva.services.IProdutoService;
import br.com.jcsilva.services.ProdutoService;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.math.BigDecimal;

public class ProdutoServiceTest {

    private IProdutoService produtoService;
    private Produto produto;

    public ProdutoServiceTest() {
        IProdutoJpaDAO dao = new ProdutoDaoMock();
        produtoService = new ProdutoService(dao);
    }

    @Before
    public void init() {
        produto = new Produto();
        produto.setCodigo("A1");
        produto.setDescricao("Produto 1");
        produto.setNome("Produto 1");
        produto.setValor(BigDecimal.TEN);
        produto.setEstoque(100);
    }

    @Test
    public void pesquisar() throws DAOException, TipoChaveNaoEncontradaException {
        produtoService.cadastrar(produto);

        Produto produtor = this.produtoService.consultar(produto.getCodigo());
        Assert.assertNotNull(produtor);
    }

    @Test
    public void salvar() throws TipoChaveNaoEncontradaException, DAOException {
        Produto retorno = produtoService.cadastrar(produto);
        Assert.assertNotNull(retorno);
        Assert.assertNotNull(retorno.getId());
    }

    @Test
    public void excluir() throws DAOException, TipoChaveNaoEncontradaException {
        Produto produtoCadastrado = produtoService.cadastrar(produto);
        Assert.assertNotNull(produtoCadastrado);

        produtoService.excluir(produtoCadastrado);

        Produto produtoConsultado = produtoService.consultar(produto.getCodigo());
        Assert.assertNull(produtoConsultado);
    }

    @Test
    public void alterarProduto() throws TipoChaveNaoEncontradaException, DAOException {
        Produto produtoCadastrado = produtoService.cadastrar(produto);
        Assert.assertNotNull(produtoCadastrado);

        produtoCadastrado.setNome("Produto Alterado");
        produtoCadastrado.setEstoque(50);
        Produto produtoAlterado = produtoService.alterar(produtoCadastrado);

        Assert.assertNotNull(produtoAlterado);
        Assert.assertEquals("Produto Alterado", produtoAlterado.getNome());
        Assert.assertEquals(Integer.valueOf(50), produtoAlterado.getEstoque());
    }
}