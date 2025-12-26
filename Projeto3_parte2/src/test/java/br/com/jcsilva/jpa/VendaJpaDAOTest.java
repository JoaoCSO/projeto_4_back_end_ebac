package br.com.jcsilva.jpa;

import br.com.jcsilva.dao.jpa.ClienteJpaDAO;
import br.com.jcsilva.dao.jpa.IClienteJpaDAO;
import br.com.jcsilva.dao.jpa.IProdutoJpaDAO;
import br.com.jcsilva.dao.jpa.IVendaJpaDAO;
import br.com.jcsilva.dao.jpa.ProdutoJpaDAO;
import br.com.jcsilva.dao.jpa.VendaJpaDAO;
import br.com.jcsilva.domain.Cliente;
import br.com.jcsilva.domain.Produto;
import br.com.jcsilva.domain.Venda;
import br.com.jcsilva.domain.Venda.Status;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Collection;

import static org.junit.Assert.*;

public class VendaJpaDAOTest {

    private IVendaJpaDAO vendaDao;
    private IClienteJpaDAO clienteDao;
    private IProdutoJpaDAO produtoDao;
    private Cliente cliente;
    private Produto produto;

    public VendaJpaDAOTest() {
        vendaDao = new VendaJpaDAO();
        clienteDao = new ClienteJpaDAO();
        produtoDao = new ProdutoJpaDAO();
    }

    @Before
    public void init() throws TipoChaveNaoEncontradaException, DAOException {
        this.cliente = cadastrarCliente();
        this.produto = cadastrarProduto("A1", BigDecimal.TEN);
    }

    @After
    public void end() throws DAOException {
        excluirVendas();
        excluirProdutos();
        clienteDao.excluir(this.cliente);
    }

    private void excluirVendas() throws DAOException {
        Collection<Venda> list = vendaDao.buscarTodos();
        for (Venda venda : list) {
            vendaDao.excluir(venda);
        }
    }

    private void excluirProdutos() throws DAOException {
        Collection<Produto> list = produtoDao.buscarTodos();
        for (Produto prod : list) {
            produtoDao.excluir(prod);
        }
    }

    private Produto cadastrarProduto(String codigo, BigDecimal valor)
            throws TipoChaveNaoEncontradaException, DAOException {
        Produto produto = new Produto();
        produto.setCodigo(codigo);
        produto.setDescricao("Produto 1");
        produto.setNome("Produto 1");
        produto.setValor(valor);
        produto.setEstoque(100);
        return produtoDao.cadastrar(produto);
    }

    private Cliente cadastrarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = new Cliente();
        cliente.setCpf(12312312312L);
        cliente.setNome("João");
        cliente.setCidade("São Paulo");
        cliente.setEnd("End");
        cliente.setEstado("SP");
        cliente.setNumero(10);
        cliente.setTel(1199999999L);
        cliente.setEmail("joao@email.com");
        return clienteDao.cadastrar(cliente);
    }

    private Venda criarVenda(String codigo) {
        Venda venda = new Venda();
        venda.setCodigo(codigo);
        venda.setDataVenda(Instant.now());
        venda.setCliente(this.cliente);
        venda.setStatus(Status.INICIADA);
        venda.adicionarProduto(this.produto, 2);
        return venda;
    }

    @Test
    public void pesquisar() throws TipoChaveNaoEncontradaException, DAOException {
        Venda venda = criarVenda("A1");
        vendaDao.cadastrar(venda);

        Venda vendaConsultada = vendaDao.consultarComCollection(venda.getCodigo());
        assertNotNull(vendaConsultada);
        assertEquals(venda.getCodigo(), vendaConsultada.getCodigo());
    }

    @Test
    public void salvar() throws TipoChaveNaoEncontradaException, DAOException {
        Venda venda = criarVenda("A2");
        vendaDao.cadastrar(venda);
        assertNotNull(venda);
        assertNotNull(venda.getId());

        assertTrue(venda.getValorTotal().equals(BigDecimal.valueOf(20)));
        assertTrue(venda.getStatus().equals(Status.INICIADA));

        Venda vendaConsultada = vendaDao.consultarComCollection(venda.getCodigo());
        assertTrue(vendaConsultada.getId() != null);
        assertEquals(venda.getCodigo(), vendaConsultada.getCodigo());
    }

    @Test
    public void cancelarVenda() throws TipoChaveNaoEncontradaException, DAOException {
        String codigoVenda = "A3";
        Venda venda = criarVenda(codigoVenda);
        vendaDao.cadastrar(venda);
        assertNotNull(venda);
        assertEquals(codigoVenda, venda.getCodigo());

        vendaDao.cancelarVenda(venda);

        Venda vendaConsultada = vendaDao.consultarComCollection(codigoVenda);
        assertEquals(codigoVenda, vendaConsultada.getCodigo());
        assertEquals(Status.CANCELADA, vendaConsultada.getStatus());
    }

    @Test
    public void finalizarVenda() throws TipoChaveNaoEncontradaException, DAOException {
        String codigoVenda = "A4";
        Venda venda = criarVenda(codigoVenda);
        vendaDao.cadastrar(venda);
        assertNotNull(venda);
        assertEquals(codigoVenda, venda.getCodigo());

        vendaDao.finalizarVenda(venda);

        Venda vendaConsultada = vendaDao.consultarComCollection(codigoVenda);
        assertEquals(venda.getCodigo(), vendaConsultada.getCodigo());
        assertEquals(Status.CONCLUIDA, vendaConsultada.getStatus());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void tentarAdicionarProdutosVendaFinalizada()
            throws TipoChaveNaoEncontradaException, DAOException {
        String codigoVenda = "A5";
        Venda venda = criarVenda(codigoVenda);
        vendaDao.cadastrar(venda);
        assertNotNull(venda);
        assertEquals(codigoVenda, venda.getCodigo());

        vendaDao.finalizarVenda(venda);
        Venda vendaConsultada = vendaDao.consultarComCollection(codigoVenda);
        assertEquals(venda.getCodigo(), vendaConsultada.getCodigo());
        assertEquals(Status.CONCLUIDA, vendaConsultada.getStatus());

        vendaConsultada.adicionarProduto(this.produto, 1);
    }
}