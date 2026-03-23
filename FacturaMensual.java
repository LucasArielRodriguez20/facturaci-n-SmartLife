/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication3;

/**
 *
 * @author dario
 */

public class FacturaMensual {
    private Cliente cliente;

    public FacturaMensual(Cliente cliente) {
        this.cliente = cliente;
    }

    public double calcularMonto() {
        return cliente.getPlan().calcularMonto(cliente);
    }
}
