
package javaapplication3;



public class Main {
    public static void main(String[] args) {

        Plan plan = new PlanComercio(1000, 50);
        Cliente cliente = new Cliente(plan, 4);

        FacturaMensual factura = new FacturaMensual(cliente);

        System.out.println("Monto: " + factura.calcularMonto());
    }
}
        