/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author gnoe2
 */
//hola noe
//hola noe2
public class Compra extends Movimiento implements Contabilidad {

    public Compra(double monto) {
        super(monto);
    }

    @Override
    public void registrarMovimiento() {

        System.out.println("=== COMPRA ===");
        System.out.println("DEBE: Insumos $" + monto);
        System.out.println("HABER: Caja $" + monto);

    }
}
