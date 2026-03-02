package com.ejercicios.test;

public class SecretarioEmpleado implements Empleado {
    @Override
    public String getTareas(){
        return "Gestiono las cuestiones relativas a mis jefes de sección";
    }
    @Override
    public String getRol(){
        return "Secretario";
    }
}
