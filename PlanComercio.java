/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication3;

/**
 *
 * @author dario
 */
public class PlanComercio implements Plan {
    private double tarifaBase;
    private double costoPorDispositivo;

    public PlanComercio(double tarifaBase, double costoPorDispositivo) {
        this.tarifaBase = tarifaBase;
        this.costoPorDispositivo = costoPorDispositivo;
    }

    @Override
    public double calcularMonto(Cliente cliente) {
        return tarifaBase + cliente.getCantidadDispositivos() * costoPorDispositivo;
    }
}
