/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp;

import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 *
 * @author Felipe
 */
public class IngressoGestaoServiceTest {

    @Test
    void consultarQuantidadeTotalDeIngressos() {

        List<Integer> ingressos = List.of(1, 2, 3, 4, 5);
        int resultado = ingressos.size();
        assertEquals(5, resultado);
    }

    @Test
    void calcularIngressosVendidosEDisponiveis() {

        int total = 100;
        int vendidos = 65;

        int disponiveis = total - vendidos;

        assertEquals(65, vendidos);
        assertEquals(35, disponiveis);
    }

    @Test
    void calcularPercentualDeIngressosVendidos() {

        int total = 100;
        int vendidos = 65;

        double resultado = (double) vendidos / total * 100;

        assertEquals(65.0, resultado);
    }

    @Test
    void calcularValorArrecadadoComIngressosVendidos() {

        BigDecimal ingresso1 = new BigDecimal("50.00");
        BigDecimal ingresso2 = new BigDecimal("75.00");
        BigDecimal ingresso3 = new BigDecimal("100.00");

        BigDecimal resultado = ingresso1
                .add(ingresso2)
                .add(ingresso3);

        assertEquals(new BigDecimal("225.00"), resultado);
    }
}
