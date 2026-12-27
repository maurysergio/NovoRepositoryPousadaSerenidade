/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.serenidade.pousada.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "reserva")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idReserva;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "id_quarto")
    private Quarto quarto;

    @Temporal(TemporalType.DATE)
    @Column(name = "data_entrada")
    private Date dataEntrada;

    @Temporal(TemporalType.DATE)
    @Column(name = "data_saida")
    private Date dataSaida;

    @Column(nullable = false)
    private String status;

    public int calcularDiarias() {
        if (dataEntrada == null || dataSaida == null) {
            return 1;
        }
        long diffMs = dataSaida.getTime() - dataEntrada.getTime();
        long dias = diffMs / (1000L * 60 * 60 * 24);
        return (dias <= 0) ? 1 : (int) dias;
    }

    public double calcularValorTotal() {
        double valorDiaria = (quarto != null && quarto.getCategoria() != null)
                ? quarto.getCategoria().getValor()
                : 0.0;
        return calcularDiarias() * valorDiaria;
    }

    public Integer getIdReserva() { return idReserva; }
    public void setIdReserva(Integer idReserva) { this.idReserva = idReserva; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Quarto getQuarto() { return quarto; }
    public void setQuarto(Quarto quarto) { this.quarto = quarto; }

    public Date getDataEntrada() { return dataEntrada; }
    public void setDataEntrada(Date dataEntrada) { this.dataEntrada = dataEntrada; }

    public Date getDataSaida() { return dataSaida; }
    public void setDataSaida(Date dataSaida) { this.dataSaida = dataSaida; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

