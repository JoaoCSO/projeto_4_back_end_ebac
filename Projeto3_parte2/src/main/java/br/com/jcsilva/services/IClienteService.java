package br.com.jcsilva.services;

import br.com.jcsilva.domain.Cliente;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.services.generic.IGenericService;

public interface IClienteService extends IGenericService<Cliente, Long> {

    Cliente buscarPorCPF(Long cpf) throws DAOException;
}