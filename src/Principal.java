/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author gnoe2
 */
public class Principal {
 
    public static void main(String[] args) {

        Contabilidad c1 = new Venta(250);

        Contabilidad c2 = new Compra(100);

        c1.registrarMovimiento();

        System.out.println("----------------");

        c2.registrarMovimiento();

    }
}
