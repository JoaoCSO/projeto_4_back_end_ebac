package br.com.jcsilva.dao.jpa;

import br.com.jcsilva.domain.Venda;
import br.com.jcsilva.domain.Venda.Status;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

public class VendaJpaDAO extends GenericJpaDAO<Venda, String> implements IVendaJpaDAO {

    public VendaJpaDAO() {
        super();
    }

    @Override
    protected Class<Venda> getTipoClasse() {
        return Venda.class;
    }

    @Override
    protected String getNomeCampoChave() {
        return "codigo";
    }

    @Override
    public void finalizarVenda(Venda venda) throws TipoChaveNaoEncontradaException, DAOException {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Venda vendaManaged = em.merge(venda);
            vendaManaged.setStatus(Status.CONCLUIDA);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new DAOException("ERRO FINALIZANDO VENDA", e);
        } finally {
            em.close();
        }
    }

    @Override
    public void cancelarVenda(Venda venda) throws TipoChaveNaoEncontradaException, DAOException {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Venda vendaManaged = em.merge(venda);
            vendaManaged.setStatus(Status.CANCELADA);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new DAOException("ERRO CANCELANDO VENDA", e);
        } finally {
            em.close();
        }
    }

    @Override
    public Venda consultarComCollection(String codigo) throws DAOException {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT v FROM Venda v " +
                    "LEFT JOIN FETCH v.produtos p " +
                    "LEFT JOIN FETCH p.produto " +
                    "LEFT JOIN FETCH v.cliente " +
                    "WHERE v.codigo = :codigo";
            TypedQuery<Venda> query = em.createQuery(jpql, Venda.class);
            query.setParameter("codigo", codigo);
            return query.getSingleResult();
        } catch (javax.persistence.NoResultException e) {
            return null;
        } catch (Exception e) {
            throw new DAOException("ERRO CONSULTANDO VENDA COM PRODUTOS", e);
        } finally {
            em.close();
        }
    }

    @Override
    public Venda cadastrar(Venda entity) throws TipoChaveNaoEncontradaException, DAOException {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
            return entity;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new DAOException("ERRO CADASTRANDO VENDA", e);
        } finally {
            em.close();
        }
    }
}