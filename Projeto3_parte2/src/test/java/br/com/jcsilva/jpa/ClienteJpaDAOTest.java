package br.com.jcsilva.jpa;

import br.com.jcsilva.dao.jpa.ClienteJpaDAO;
import br.com.jcsilva.dao.jpa.IClienteJpaDAO;
import br.com.jcsilva.domain.Cliente;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;
import org.junit.After;
import org.junit.Assert;
import org.junit.Test;

import java.util.Collection;

import static org.junit.Assert.*;

public class ClienteJpaDAOTest {

    private IClienteJpaDAO clienteDao;

    public ClienteJpaDAOTest() {
        clienteDao = new ClienteJpaDAO();
    }

    @After
    public void end() throws DAOException {
        Collection<Cliente> list = clienteDao.buscarTodos();
        list.forEach(cli -> {
            try {
                clienteDao.excluir(cli);
            } catch (DAOException e) {
                e.printStackTrace();
            }
        });
    }

    private Cliente criarCliente(Long cpf) {
        Cliente cliente = new Cliente();
        cliente.setCpf(cpf);
        cliente.setNome("João");
        cliente.setCidade("São Paulo");
        cliente.setEnd("End");
        cliente.setEstado("SP");
        cliente.setNumero(10);
        cliente.setTel(1199999999L);
        cliente.setEmail("joao@email.com");
        return cliente;
    }

    @Test
    public void pesquisarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = criarCliente(12312312312L);
        clienteDao.cadastrar(cliente);

        Cliente clienteConsultado = clienteDao.consultar(cliente.getCpf());
        assertNotNull(clienteConsultado);
        assertEquals(cliente.getCpf(), clienteConsultado.getCpf());
        assertEquals(cliente.getEmail(), clienteConsultado.getEmail());

        clienteDao.excluir(cliente);
    }

    @Test
    public void salvarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = criarCliente(56565656565L);
        Cliente clienteCadastrado = clienteDao.cadastrar(cliente);
        assertNotNull(clienteCadastrado);
        assertNotNull(clienteCadastrado.getId());

        Cliente clienteConsultado = clienteDao.consultar(cliente.getCpf());
        assertNotNull(clienteConsultado);
        assertEquals("joao@email.com", clienteConsultado.getEmail());

        clienteDao.excluir(cliente);
    }

    @Test
    public void excluirCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = criarCliente(56565656565L);
        clienteDao.cadastrar(cliente);

        Cliente clienteConsultado = clienteDao.consultar(cliente.getCpf());
        assertNotNull(clienteConsultado);

        clienteDao.excluir(cliente);
        clienteConsultado = clienteDao.consultar(cliente.getCpf());
        assertNull(clienteConsultado);
    }

    @Test
    public void alterarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = criarCliente(56565656565L);
        clienteDao.cadastrar(cliente);

        Cliente clienteConsultado = clienteDao.consultar(cliente.getCpf());
        assertNotNull(clienteConsultado);

        clienteConsultado.setNome("João Carlos");
        clienteConsultado.setEmail("joaocarlos@email.com");
        clienteDao.alterar(clienteConsultado);

        Cliente clienteAlterado = clienteDao.consultar(clienteConsultado.getCpf());
        assertNotNull(clienteAlterado);
        assertEquals("João Carlos", clienteAlterado.getNome());
        assertEquals("joaocarlos@email.com", clienteAlterado.getEmail());

        clienteDao.excluir(cliente);
    }

    @Test
    public void buscarTodos() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = criarCliente(56565656565L);
        clienteDao.cadastrar(cliente);

        Cliente cliente1 = criarCliente(56565656569L);
        clienteDao.cadastrar(cliente1);

        Collection<Cliente> list = clienteDao.buscarTodos();
        assertTrue(list != null);
        assertTrue(list.size() == 2);

        list.forEach(cli -> {
            try {
                clienteDao.excluir(cli);
            } catch (DAOException e) {
                e.printStackTrace();
            }
        });

        Collection<Cliente> list1 = clienteDao.buscarTodos();
        assertTrue(list1 != null);
        assertTrue(list1.size() == 0);
    }
}