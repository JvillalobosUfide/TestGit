
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package evaluacion;
/**
 *
 * @author josue
 */
//Aca estan los atributos de las habitaciones 
public class Habitacion {
    private int numero;
    private String tipo;
    private String estado;
    private double precio;
//Este es el contstructor de los atributos de las habitaciones
public Habitacion(int numero, String tipo, String estado, double precio) {
    this.numero = numero;
    this.tipo = tipo;
    this.estado = estado;
    this.precio = precio;
    }

///////////////////////////////Abajo de esta linea se encuentran todos los setters y getters de los atributos
///de cada una de las habitaciones

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
