/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package evaluacion;

import javax.swing.JOptionPane;

/**
 *
 * @author josue
 */
public class Evaluacion {

    /**
     * @param args the command line arguments
     */
    @SuppressWarnings("empty-statement")
    public static void main(String[] args) {
    Registro hotel = new Registro();
    JOptionPane.showMessageDialog(null,"Sistema del hotel iniciado");
    int opcion;
        
//En este ciclo do while, lo que se hace es que se mantenga el ciclo con el cual el usuario interactua y realiza las acciones.
    do {
        opcion = Integer.parseInt(JOptionPane.showInputDialog("Sistema hotel.\n"
                + "1.Visualizar habitaciones\n"
                + "2.Modificar habitacion.\n"
                + "3.Realizar reserva.\n"
                + "4.Resumen del hotel.\n "
                + "Salir"));
// Este switch es para elegir la opcion la cual va a cumplir cada función, como puede ser la opcion 1, el visualizar las cosas.
        switch (opcion) {
        //Este case1 funciona para visualizar la matriz de las habitaciones del hotel
        case 1:
        JOptionPane.showMessageDialog(null, hotel.visualizar());
        break;
        //Este funciona para modificar las habitaciones.
        case 2:
        hotel.modificar();
        break;
        // Este funciona para las reservas
        case 3:
        hotel.reservar();
        break;
        //este da un resume de cuales son las habitaciones ocupadas, sucias, y libres.
        case 4:
        JOptionPane.showMessageDialog(null,hotel.resumen());
        break;
        //El ultimo case es para que uno se pueda salir y finalizar el proceso.
        case 5:
        JOptionPane.showMessageDialog(null, "Programa finalizado");
        break;
        //funciona para que en caso de que alguien ejecute un numero no valido aparezca "Opcion incorrecta"
        default:
        JOptionPane.showMessageDialog(null, "Opcion incorrecta");
   }
  } while (opcion != 5);
 }
}
    
    