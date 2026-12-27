/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.serenidade.pousada.pousadaserenidadefinal.model;

import com.serenidade.pousada.model.CategoriaQuarto;
import com.serenidade.pousada.model.Quarto;
import com.serenidade.pousada.model.Reserva;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;


public class ReservaTest {
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/mm/yyyy");

@Test
public void devedCalcularTresDiasCorretamente() throws ParseException{
    Reserva reserva = new Reserva();
    reserva.setDataEntrada(sdf.parse("10/12/2026"));
    reserva.setDataSaida(sdf.parse("13/12/2026"));
    
    int diarias = reserva.calcularDiarias();
    
    assertEquals(3, diarias, " A diferença entre 20/12/2026 e 13/12/2026 deve se de 3 diarias.");
        
}

    @Test
    public void deveRetornarMinimoDeUmaDiariaQuandoEntradaESaidaForemNoMesmoDia() throws ParseException {
        Reserva reserva = new Reserva();
        reserva.setDataEntrada(sdf.parse("10/12/2026"));
        reserva.setDataSaida(sdf.parse("10/12/2026"));

        int diarias = reserva.calcularDiarias();

        assertEquals(1, diarias, "Mesmo dia de entrada e saída deve cobrar no mínimo 1 diária.");
    }

    @Test
    public void deveCalcularValorTotalDaReservaCorretamente() throws ParseException {
        CategoriaQuarto categoria = new CategoriaQuarto();
        categoria.setCategoria("Suíte Master");
        categoria.setValor(350.00);

        Quarto quarto = new Quarto();
        quarto.setNumero(101);
        quarto.setCategoria(categoria);

        Reserva reserva = new Reserva();
        reserva.setQuarto(quarto);
        reserva.setDataEntrada(sdf.parse("10/12/2026"));
        reserva.setDataSaida(sdf.parse("14/12/2026")); // 4 diárias

        double valorTotal = reserva.calcularValorTotal();

        assertEquals(1400.00, valorTotal, 0.01, "4 diárias de R$ 350,00 devem totalizar R$ 1.400,00.");
    }

    @Test
    public void deveRetornarZeroQuandoQuartoOuCategoriaForemNulos() throws ParseException {
        Reserva reserva = new Reserva();
        reserva.setDataEntrada(sdf.parse("10/12/2026"));
        reserva.setDataSaida(sdf.parse("12/12/2026"));

        double valorTotal = reserva.calcularValorTotal();

        assertEquals(0.0, valorTotal, 0.01, "Sem quarto vinculado, o valor total deve ser zero.");
    }
}
