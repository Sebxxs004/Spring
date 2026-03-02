package com.ejercicios.test;

public class JefeEmpleado implements Empleado {
    @Override
    public String getTareas(){
        return "Gestiono las cuestiones relativas a mis empleados de sección";
    }
    @Override
    public String getRol(){
        return "Jefe de sección";
    }
}
