/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejercicio1lab2;

/**
 *
 * @author Atahualpa
 */
public class Empleado {
    
    public String nombre;
    public int legajo;
    public double sueldo;

    public Empleado(String nombre, int legajo, double sueldo) {
        this.nombre = nombre;
        this.legajo = legajo;
        this.sueldo = sueldo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getLegajo() {
        return legajo;
    }

    public void setLegajo(int legajo) {
        this.legajo = legajo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }
    @Override
    public String toString(){
        return "Empleado{" + "nombre: " + nombre +
                ", legajo: " + legajo + ", sueldo: "+
                sueldo;
    }
    
}
