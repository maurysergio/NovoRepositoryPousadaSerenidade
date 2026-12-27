/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.serenidade.pousada.Dao;



import jakarta.persistence.EntityManager;
import java.util.Collections;
import java.util.List;

public abstract class GenericDao<T> implements Repository<T> {

    private final Class<T> entityClass;

    protected GenericDao(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    @Override
    public boolean salvar(T entidade) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(entidade);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("Erro ao salvar " + entityClass.getSimpleName() + ": " + e.getMessage());
            return false;
        } finally {
            em.close();
        }
    }

    @Override
    public T buscarPorId(int id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(entityClass, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<T> listar() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            String jpql = "SELECT e FROM " + entityClass.getSimpleName() + " e";
            return em.createQuery(jpql, entityClass).getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao listar " + entityClass.getSimpleName() + ": " + e.getMessage());
            return Collections.emptyList();
        } finally {
            em.close();
        }
    }

    @Override
    public boolean excluir(int id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            T entidade = em.find(entityClass, id);
            if (entidade != null) {
                em.getTransaction().begin();
                em.remove(entidade);
                em.getTransaction().commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("Erro ao excluir " + entityClass.getSimpleName() + ": " + e.getMessage());
            return false;
        } finally {
            em.close();
        }
    }
}

