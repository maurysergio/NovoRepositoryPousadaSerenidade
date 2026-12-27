/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.serenidade.pousada.Dao;

// ReservaDao.java


import com.serenidade.pousada.model.Reserva;
import jakarta.persistence.EntityManager;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class ReservaDao extends GenericDao<Reserva> {

    public ReservaDao() {
        super(Reserva.class);
    }

    public boolean isQuartoOcupado(int idQuarto, Date dataEntrada, Date dataSaida) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            String jpql = "SELECT COUNT(r) FROM Reserva r "
                        + "WHERE r.quarto.idQuarto = :idQuarto "
                        + "AND r.status IN ('RESERVADA', 'HOSPEDADO') "
                        + "AND (:dataEntrada < r.dataSaida AND :dataSaida > r.dataEntrada)";

            Long total = em.createQuery(jpql, Long.class)
                           .setParameter("idQuarto", idQuarto)
                           .setParameter("dataEntrada", dataEntrada)
                           .setParameter("dataSaida", dataSaida)
                           .getSingleResult();
            return total > 0;
        } catch (Exception e) {
            System.err.println("Erro ao verificar disponibilidade: " + e.getMessage());
            return false;
        } finally {
            em.close();
        }
    }

    public List<Reserva> buscarPorCliente(String nome) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            String jpql = "SELECT r FROM Reserva r WHERE LOWER(r.cliente.nome) LIKE LOWER(:nome)";
            return em.createQuery(jpql, Reserva.class)
                     .setParameter("nome", "%" + nome + "%")
                     .getResultList();
        } catch (Exception e) {
            System.err.println("Erro ao buscar reserva por cliente: " + e.getMessage());
            return Collections.emptyList();
        } finally {
            em.close();
        }
    }

    public boolean atualizarStatus(int idReserva, String novoStatus) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            Reserva r = em.find(Reserva.class, idReserva);
            if (r != null) {
                em.getTransaction().begin();
                r.setStatus(novoStatus);
                em.getTransaction().commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("Erro ao atualizar status da reserva: " + e.getMessage());
            return false;
        } finally {
            em.close();
        }
    }
}

