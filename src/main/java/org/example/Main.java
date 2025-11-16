package org.example;

import dao.empleadodao;

public class Main {
    public static void main(String[] args) {
        empleadodao dao = new empleadodao();

        // Listar todos los empleados usando Statement
        System.out.println("Listado de todos los empleados:");
        dao.listarEmpleados();

        // Buscar empleado por ID usando PreparedStatement
        System.out.println("\nBuscar empleado con ID 2:");
        dao.empleadoPorId(2);

        // Llamar al procedimiento obtener_empleado usando CallableStatement
        System.out.println("\nLlamar al procedimiento obtener_empleado con ID 3:");
        dao.obtenerEmpleadoProcedimiento(3);
    }
}

