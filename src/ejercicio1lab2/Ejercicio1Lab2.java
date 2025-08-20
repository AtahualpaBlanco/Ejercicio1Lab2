/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejercicio1lab2;

import java.util.*;

public class Ejercicio1Lab2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     
        Scanner entrada = new Scanner(System.in);
        ArrayList <Empleado> listaEmpleado = new ArrayList<Empleado>();
        String respuesta;
        
        
        //Cargar
        do{
            System.out.println("Ingrese Nombre: ");
            String nombre = entrada.nextLine();
            
            System.out.println("Ingrese Legajo: ");
            int legajo = Integer.parseInt(entrada.nextLine());
            
            System.out.println("Ingrese Sueldo: ");
            double sueldo = Double.parseDouble(entrada.nextLine());
            
            //Creamos le Emplado
            Empleado emp = new Empleado(nombre, legajo, sueldo);
            listaEmpleado.add(emp);
            
            //Corroboramos si continua 
            System.out.println("Desea continuar? (s / n )");
            respuesta = entrada.nextLine();
            
        }while (respuesta.equals("s") ||  respuesta.equals("S"));
        
        //Mostrar empleado 
        System.out.println("---Lista Empleado---");
        for(int i = 0 ; i < listaEmpleado.size(); i++){
            System.out.println(listaEmpleado.get(i));
        }
        
        //Buscar y eliminar empleado
        System.out.println("Legajo del Empleado a eliminar");
        int legajoBuscar = Integer.parseInt(entrada.nextLine());
        boolean encontrado  = true;
        
        Iterator<Empleado> it = listaEmpleado.iterator();
        while (it.hasNext()){
            Empleado e  = it.next();
            if (e.getLegajo() == legajoBuscar){
                it.remove();
                System.out.println("Legajo empleado: " + legajoBuscar + " Eliminado");
                encontrado = true;
                break;
            }
        }
        
        if (!encontrado) {
            System.out.println("No se encontró un empleado con legajo " + legajoBuscar);
        }
        
        //Odenar A-Z comparator
        Collections.sort(listaEmpleado, new Comparator<Empleado>() {
            @Override
            public int compare(Empleado t, Empleado t1) {
                return t.getNombre().compareTo(t1.getNombre());
            }
        });
        
        System.out.println("Emplados de la A-Z");{
        for(int i = 0; i < listaEmpleado.size(); i ++ ){
            System.out.println(listaEmpleado.get(i));
        }
    }
        
        //Orden Sueldo + a -
          Collections.sort(listaEmpleado, new Comparator<Empleado>() {
            @Override
            public int compare(Empleado t, Empleado t1) {
                return Double.compare(t.getSueldo(), t1.getSueldo());
            }
        });
        
          System.out.println("Empleado Ordenados por sueldo(Mayora a Menor)");
          for(int i = 0; i < listaEmpleado.size(); i++){
              System.out.println(listaEmpleado.get(i));
          }
        
        
        
    }
}
