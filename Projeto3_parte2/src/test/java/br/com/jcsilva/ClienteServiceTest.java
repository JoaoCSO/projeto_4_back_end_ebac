package br.com.jcsilva;

import br.com.jcsilva.dao.ClienteDaoMock;
import br.com.jcsilva.dao.jpa.IClienteJpaDAO;
import br.com.jcsilva.domain.Cliente;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;
import br.com.jcsilva.services.ClienteService;
import br.com.jcsilva.services.IClienteService;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class ClienteServiceTest {

    private IClienteService clienteService;
    private Cliente cliente;

    public ClienteServiceTest() {
        IClienteJpaDAO dao = new ClienteDaoMock();
        clienteService = new ClienteService(dao);
    }

    @Before
    public void init() {
        cliente = new Cliente();
        cliente.setCpf(12312312312L);
        cliente.setNome("João");
        cliente.setCidade("São Paulo");
        cliente.setEnd("End");
        cliente.setEstado("SP");
        cliente.setNumero(10);
        cliente.setTel(1199999999L);
        cliente.setEmail("joao@email.com");
    }

    @Test
    public void pesquisarCliente() throws DAOException, TipoChaveNaoEncontradaException {
        clienteService.cadastrar(cliente);

        Cliente clienteConsultado = clienteService.buscarPorCPF(cliente.getCpf());
        Assert.assertNotNull(clienteConsultado);
        Assert.assertEquals(cliente.getCpf(), clienteConsultado.getCpf());
    }

    @Test
    public void salvarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente retorno = clienteService.cadastrar(cliente);
        Assert.assertNotNull(retorno);
        Assert.assertNotNull(retorno.getId());
    }

    @Test
    public void excluirCliente() throws DAOException, TipoChaveNaoEncontradaException {
        Cliente clienteCadastrado = clienteService.cadastrar(cliente);
        Assert.assertNotNull(clienteCadastrado);

        clienteService.excluir(clienteCadastrado);

        Cliente clienteConsultado = clienteService.buscarPorCPF(cliente.getCpf());
        Assert.assertNull(clienteConsultado);
    }

    @Test
    public void alterarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente clienteCadastrado = clienteService.cadastrar(cliente);
        Assert.assertNotNull(clienteCadastrado);

        clienteCadastrado.setNome("João Carlos");
        clienteCadastrado.setEmail("joaocarlos@email.com");
        Cliente clienteAlterado = clienteService.alterar(clienteCadastrado);

        Assert.assertNotNull(clienteAlterado);
        Assert.assertEquals("João Carlos", clienteAlterado.getNome());
        Assert.assertEquals("joaocarlos@email.com", clienteAlterado.getEmail());
    }
}