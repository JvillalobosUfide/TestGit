/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package evaluacion;

import javax.swing.JOptionPane;

/**
 *
 * @author josue
 */
public class Registro {
     Habitacion[][] habitaciones = new Habitacion[5][5];
//Aca se encuentra la matriz de las habitaciones, cada una cuenta con su numero, su estado, su caracteristica y su perecio
    public Registro() {
        habitaciones[0][0] = new Habitacion(101,"Simple","Libre",30);
        habitaciones[0][1] = new Habitacion(102,"Doble","Libre",30);
        habitaciones[0][2] = new Habitacion(103,"Simple","Libre",30);
        habitaciones[0][3] = new Habitacion(104,"Doble","Libre",30);
        habitaciones[0][4] = new Habitacion(105,"Simple","Sucia",40);

        habitaciones[1][0] = new Habitacion(201,"Simple","Libre",40);
        habitaciones[1][1] = new Habitacion(202,"Doble","Libre",40);
        habitaciones[1][2] = new Habitacion(203,"Simple","Libre",40);
        habitaciones[1][3] = new Habitacion(204,"Doble","Libre",40);
        habitaciones[1][4] = new Habitacion(205,"Simple","Sucia",40);

        habitaciones[2][0] = new Habitacion(301,"Doble","Sucia",50);
        habitaciones[2][1] = new Habitacion(302,"Doble","Libre",60);
        habitaciones[2][2] = new Habitacion(303,"Simple","Libre",40);
        habitaciones[2][3] = new Habitacion(304,"Doble","Libre",30);
        habitaciones[2][4] = new Habitacion(305,"Simple","Sucia",40);

        habitaciones[3][0] = new Habitacion(401,"Simple","Ocupada",50);
        habitaciones[3][1] = new Habitacion(402,"Doble","Libre",60);
        habitaciones[3][2] = new Habitacion(403,"Simple","Libre",40);
        habitaciones[3][3] = new Habitacion(404,"Doble","Libre",40);
        habitaciones[3][4] = new Habitacion(405,"Simple","Sucia",40);
        
        habitaciones[4][0] = new Habitacion(501,"Simple","Libre",50);
        habitaciones[4][1] = new Habitacion(502,"Doble","Libre",60);
        habitaciones[4][2] = new Habitacion(503,"Simple","Libre",40);
        habitaciones[4][3] = new Habitacion(504,"Doble","Libre",40);
        habitaciones[4][4] = new Habitacion(505,"Simple","Sucia",40);
    }
// Esto logra hacer que se visualice la matriz en el main.    
public String visualizar() {
    String m = "";
    for(int i=0;i<habitaciones.length;i++){
    for(int j=0;j<habitaciones[i].length;j++){
    m += "["+habitaciones[i][j].getNumero()+" "+habitaciones[i][j].getTipo()+" "+habitaciones[i][j].getEstado()+" $"+habitaciones[i][j].getPrecio()+"] ";
      }
    m += "\n";
    }
    return m;
}
//Esta funcion nos ayuda en modificar los atributos de la habitacion que elijamos
public void modificar() {
    int num = Integer.parseInt(JOptionPane.showInputDialog("Numero de habitacion"));
    for(int i=0;i<5;i++){
    for(int j=0;j<5;j++){
    if(habitaciones[i][j].getNumero()==num){
    habitaciones[i][j].setTipo(JOptionPane.showInputDialog("Tipo"));
    habitaciones[i][j].setEstado(JOptionPane.showInputDialog("Estado"));
    habitaciones[i][j].setPrecio(Double.parseDouble(JOptionPane.showInputDialog("Precio")));
    JOptionPane.showMessageDialog(null,"Modificada");
   }
  }
 }
}
//esta tiene como funciona las reservas del hotel
public void reservar() {
    int num = Integer.parseInt(JOptionPane.showInputDialog("Numero de habitacion"));
    for(int i=0;i<5;i++){
    for(int j=0;j<5;j++){
    
    if(habitaciones[i][j].getNumero()==num){
    if(habitaciones[i][j].getEstado().equals("Libre")){
    habitaciones[i][j].setEstado("Ocupada");
    JOptionPane.showMessageDialog(null,"Reserva realizada");
    }
    else{
    JOptionPane.showMessageDialog(null,"No esta libre");
    }
   }
  }
 }
}
// muetra un resumen de las habitaciones que estan utilizadas, las que no y las que estan sucias.
public String resumen(){
    int libres=0;
    int ocupadas=0;
    int sucias=0;
//El recorrido de matriz
    for(int i=0;i<5;i++){
    for(int j=0;j<5;j++){
 //
    if(habitaciones[i][j].getEstado().equals("Libre")){
    libres++;
     }else if(habitaciones[i][j].getEstado().equals("Ocupada")){
     ocupadas++;
     }else{
     sucias++;
    }
   }
  }

    return "Habitaciones libres: "+libres+"\nHabitaciones ocupadas: "+ocupadas+"\nHabitaciones sucias: "+sucias;
}


}


