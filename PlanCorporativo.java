/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication3;

/**
 *
 * @author dario
 */
public class PlanCorporativo implements Plan {
    private double tarifaBase;
    private double descuento;

    public PlanCorporativo(double tarifaBase, double descuento) {
        this.tarifaBase = tarifaBase;
        this.descuento = descuento;
    }

    @Override
    public double calcularMonto(Cliente cliente) {
        return tarifaBase - (tarifaBase * descuento);
    }
}
