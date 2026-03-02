package com.ejercicios.test;

public class UsoEmpleados {
    public static void main(String[] args) {
        //Creamos un objeto de la clase Empleado
        Empleado jefe1 = new JefeEmpleado();
        Empleado secretario1 = new SecretarioEmpleado();
        Empleado director1 = new DirectorEmpleado();
        //Uso de los objetos creados
        System.out.println("Jefe: " + jefe1.getTareas());
        System.out.println("Secretario: " + secretario1.getTareas());
        System.out.println("Director: " + director1.getTareas());
        //Este es el ejemplo general de lo que sucedería si no uso Spring
    }
}
