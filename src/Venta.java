/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author gnoe2
 */
public class Venta extends Movimiento implements Contabilidad {

    public Venta(double monto) {
        super(monto);
    }

    @Override
    public void registrarMovimiento() {

        System.out.println("=== VENTA ===");
        System.out.println("DEBE: Caja $" + monto);
        System.out.println("HABER: Ventas $" + monto);

    }
}