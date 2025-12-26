package br.com.jcsilva.jpa;

import br.com.jcsilva.dao.jpa.IProdutoJpaDAO;
import br.com.jcsilva.dao.jpa.ProdutoJpaDAO;
import br.com.jcsilva.domain.Produto;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;
import org.junit.After;
import org.junit.Assert;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.Collection;

import static org.junit.Assert.*;

public class ProdutoJpaDAOTest {

    private IProdutoJpaDAO produtoDao;

    public ProdutoJpaDAOTest() {
        produtoDao = new ProdutoJpaDAO();
    }

    @After
    public void end() throws DAOException {
        Collection<Produto> list = produtoDao.buscarTodos();
        list.forEach(prod -> {
            try {
                produtoDao.excluir(prod);
            } catch (DAOException e) {
                e.printStackTrace();
            }
        });
    }

    private Produto criarProduto(String codigo) throws TipoChaveNaoEncontradaException, DAOException {
        Produto produto = new Produto();
        produto.setCodigo(codigo);
        produto.setDescricao("Produto 1");
        produto.setNome("Produto 1");
        produto.setValor(BigDecimal.TEN);
        produto.setEstoque(100);
        return produtoDao.cadastrar(produto);
    }

    @Test
    public void pesquisar() throws TipoChaveNaoEncontradaException, DAOException {
        Produto produto = criarProduto("A1");
        assertNotNull(produto);
        Produto produtoDB = produtoDao.consultar(produto.getCodigo());
        assertNotNull(produtoDB);
        assertEquals(Integer.valueOf(100), produtoDB.getEstoque());
        produtoDao.excluir(produto);
    }

    @Test
    public void salvar() throws TipoChaveNaoEncontradaException, DAOException {
        Produto produto = criarProduto("A2");
        assertNotNull(produto);
        assertEquals(Integer.valueOf(100), produto.getEstoque());
        produtoDao.excluir(produto);
    }

    @Test
    public void excluir() throws DAOException, TipoChaveNaoEncontradaException {
        Produto produto = criarProduto("A3");
        assertNotNull(produto);
        produtoDao.excluir(produto);
        Produto produtoBD = produtoDao.consultar(produto.getCodigo());
        assertNull(produtoBD);
    }

    @Test
    public void alterarProduto() throws TipoChaveNaoEncontradaException, DAOException {
        Produto produto = criarProduto("A4");
        produto.setNome("Produto Alterado");
        produto.setEstoque(50);
        produtoDao.alterar(produto);

        Produto produtoBD = produtoDao.consultar(produto.getCodigo());
        assertNotNull(produtoBD);
        assertEquals("Produto Alterado", produtoBD.getNome());
        assertEquals(Integer.valueOf(50), produtoBD.getEstoque());

        produtoDao.excluir(produto);
    }

    @Test
    public void buscarTodos() throws DAOException, TipoChaveNaoEncontradaException {
        criarProduto("A5");
        criarProduto("A6");
        Collection<Produto> list = produtoDao.buscarTodos();
        assertTrue(list != null);
        assertTrue(list.size() == 2);

        for (Produto prod : list) {
            produtoDao.excluir(prod);
        }

        list = produtoDao.buscarTodos();
        assertTrue(list != null);
        assertTrue(list.size() == 0);
    }
}