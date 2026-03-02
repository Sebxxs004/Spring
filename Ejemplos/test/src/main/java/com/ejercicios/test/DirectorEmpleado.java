package com.ejercicios.test;

public class DirectorEmpleado implements Empleado {
    @Override
    public String getTareas(){
        return "Gestiono las cuestiones relativas a mis jefes de sección y a mis empleados de sección";
    }
    @Override
    public String getRol(){
        return "Director";
    }
}
