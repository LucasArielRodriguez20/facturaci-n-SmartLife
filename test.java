/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication3;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class FacturaTest {

    @Test
    public void testPlanHogar() {
        Plan plan = new PlanHogar(1000);
        Cliente cliente = new Cliente(plan, 5);

        FacturaMensual factura = new FacturaMensual(cliente);

        assertEquals(1000, factura.calcularMonto());
    }
}