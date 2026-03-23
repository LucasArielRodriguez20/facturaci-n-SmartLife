/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication3;

/**
 *
 * @author dario
 */
public class planHogar implements Plan
{
    private double tarifaBase;

    public PlanHogar(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    @Override
    public double calcularMonto(Cliente cliente) {
        return tarifaBase;
    }
}
