package br.com.jcsilva.dao.jpa;

import br.com.jcsilva.dao.IPersistente;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.io.Serializable;
import java.util.Collection;

public abstract class GenericJpaDAO<T extends IPersistente, E extends Serializable>
        implements IGenericJpaDAO<T, E> {

    private static EntityManagerFactory emf;

    protected abstract Class<T> getTipoClasse();

    protected abstract String getNomeCampoChave();

    static {
        emf = Persistence.createEntityManagerFactory("vendas-online-jpa");
    }

    public GenericJpaDAO() {
    }

    protected EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    @Override
    public T cadastrar(T entity) throws TipoChaveNaoEncontradaException, DAOException {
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
            throw new DAOException("ERRO CADASTRANDO OBJETO", e);
        } finally {
            em.close();
        }
    }

    @Override
    public void excluir(T entity) throws DAOException {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            T managedEntity = em.merge(entity);
            em.remove(managedEntity);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new DAOException("ERRO EXCLUINDO OBJETO", e);
        } finally {
            em.close();
        }
    }

    @Override
    public T alterar(T entity) throws TipoChaveNaoEncontradaException, DAOException {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            T managedEntity = em.merge(entity);
            em.getTransaction().commit();
            return managedEntity;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new DAOException("ERRO ALTERANDO OBJETO", e);
        } finally {
            em.close();
        }
    }

    @Override
    public T consultar(E valor) throws DAOException {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT obj FROM " + getTipoClasse().getSimpleName() + " obj WHERE obj." + getNomeCampoChave() + " = :valor";
            TypedQuery<T> query = em.createQuery(jpql, getTipoClasse());
            query.setParameter("valor", valor);
            return query.getSingleResult();
        } catch (javax.persistence.NoResultException e) {
            return null;
        } catch (Exception e) {
            throw new DAOException("ERRO CONSULTANDO OBJETO", e);
        } finally {
            em.close();
        }
    }

    @Override
    public Collection<T> buscarTodos() throws DAOException {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT obj FROM " + getTipoClasse().getSimpleName() + " obj";
            TypedQuery<T> query = em.createQuery(jpql, getTipoClasse());
            return query.getResultList();
        } catch (Exception e) {
            throw new DAOException("ERRO LISTANDO OBJETOS", e);
        } finally {
            em.close();
        }
    }
}