/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication3;

/**
 *
 * @author dario
 */
public class Cliente {
    private Plan plan;
    private int cantidadDispositivos;

    public Cliente(Plan plan, int cantidadDispositivos) {
        this.plan = plan;
        this.cantidadDispositivos = cantidadDispositivos;
    }

    public Plan getPlan() {
        return plan;
    }

    public int getCantidadDispositivos() {
        return cantidadDispositivos;
    }
}