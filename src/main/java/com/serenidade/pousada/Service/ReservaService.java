/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.serenidade.pousada.Service;



import com.serenidade.pousada.Dao.PagamentoDao;
import com.serenidade.pousada.Dao.ReservaDao;
import com.serenidade.pousada.model.Cliente;
import com.serenidade.pousada.model.Pagamento;
import com.serenidade.pousada.model.Quarto;
import com.serenidade.pousada.model.Reserva;
import java.util.Date;
import java.util.List;

public class ReservaService {

    private final ReservaDao reservaDao;
    private final PagamentoDao pagamentoDao;

    public ReservaService(ReservaDao reservaDao, PagamentoDao pagamentoDao) {
        this.reservaDao = reservaDao;
        this.pagamentoDao = pagamentoDao;
    }

    public void criarReserva(Cliente cliente, Quarto quarto, Date dataEntrada, Date dataSaida) {
        if (cliente == null || quarto == null) {
            throw new IllegalArgumentException("Cliente e quarto são obrigatórios para a reserva.");
        }
        if (dataEntrada == null || dataSaida == null) {
            throw new IllegalArgumentException("As datas de entrada e saída são obrigatórias.");
        }
        if (dataSaida.before(dataEntrada)) {
            throw new IllegalArgumentException("A data de saída deve ser igual ou posterior à data de entrada.");
        }
        if (reservaDao.isQuartoOcupado(quarto.getIdQuarto(), dataEntrada, dataSaida)) {
            throw new IllegalStateException("O Quarto " + quarto.getNumero() + " já está reservado ou ocupado neste período!");
        }

        Reserva reserva = new Reserva();
        reserva.setCliente(cliente);
        reserva.setQuarto(quarto);
        reserva.setDataEntrada(dataEntrada);
        reserva.setDataSaida(dataSaida);
        reserva.setStatus("RESERVADA");

        if (!reservaDao.salvar(reserva)) {
            throw new RuntimeException("Erro inesperado ao salvar a reserva.");
        }
    }

    public void realizarCheckIn(int idReserva) {
        Reserva reserva = reservaDao.buscarPorId(idReserva);
        if (reserva == null) {
            throw new IllegalArgumentException("Reserva não encontrada.");
        }
        reservaDao.atualizarStatus(idReserva, "HOSPEDADO");
    }

    public double realizarCheckOut(int idReserva, String formaPagamento) {
        Reserva reserva = reservaDao.buscarPorId(idReserva);
        if (reserva == null) {
            throw new IllegalArgumentException("Reserva não encontrada.");
        }
        if (formaPagamento == null || formaPagamento.trim().isEmpty()) {
            throw new IllegalArgumentException("Selecione uma forma de pagamento.");
        }

        double valorTotal = reserva.calcularValorTotal();

        Pagamento pagamento = new Pagamento();
        pagamento.setValorPago(valorTotal);
        pagamento.setMetodo(formaPagamento);
        pagamento.setCliente(reserva.getCliente());

        pagamentoDao.salvar(pagamento);
        reservaDao.atualizarStatus(idReserva, "FINALIZADO");

        return valorTotal;
    }

    public List<Reserva> listarTodas() {
        return reservaDao.listar();
    }

    public List<Reserva> buscarPorCliente(String nome) {
        return reservaDao.buscarPorCliente(nome);
    }

    public boolean cancelarReserva(int idReserva) {
        return reservaDao.excluir(idReserva);
    }
}
