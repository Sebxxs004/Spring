package com.ejercicios.test;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class UsoEmpleados {
    public static void main(String[] args) {
        /* CODE 01/03/2026
        //Creamos un objeto de la clase Empleado
        Empleado jefe1 = new JefeEmpleado();
        Empleado secretario1 = new SecretarioEmpleado();
        Empleado director1 = new DirectorEmpleado();
        //Uso de los objetos creados
        System.out.println("Jefe: " + jefe1.getTareas());
        System.out.println("Secretario: " + secretario1.getTareas());
        System.out.println("Director: " + director1.getTareas());
        //Este es el ejemplo general de lo que sucedería si no uso Spring
        */

        /*---------- USO DE SPRING ---------*/
        
        // Primero se le agrega el contexto de Spring, se le indica la ruta del archivo XML
        ClassPathXmlApplicationContext contexto = new ClassPathXmlApplicationContext("com/ejercicios/test/aplicationContext.xml");
        // Luego se obtiene el bean del contexto, se le indica el id del bean y la clase a la que pertenece
        Empleado juan = contexto.getBean("miEmpleado", Empleado.class);
        Empleado maria = contexto.getBean("miEmpleado2", Empleado.class);
        Empleado pedro = contexto.getBean("miEmpleado3", Empleado.class);
        // Uso del bean obtenido
        System.out.println("Rol: " + juan.getRol() + " \nFunciones: " + juan.getTareas());
        System.out.println("Rol: " + maria.getRol() + " \nFunciones: " + maria.getTareas());
        System.out.println("Rol: " + pedro.getRol() + " \nFunciones: " + pedro.getTareas());
        // Finalmente se cierra el contexto para liberar los recursos
        contexto.close();
    }
}
