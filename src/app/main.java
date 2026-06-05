package app;

import model.Direccion;
import model.persona;
import model.empleado;

public class main {

    public static void main(String[] args) {

        Direccion d1 = new Direccion(
                "Los Volcanes 123",
                "Llanquihue");

        Direccion d2 = new Direccion(
                "Costanera 456",
                "Puerto Varas");

        Direccion d3 = new Direccion(
                "Angelmó 789",
                "Puerto Montt");

        persona cliente = new persona(
                "Fernanda Ramirez",
                "12345678-9",
                d1);

        empleado guia = new empleado(
                "Rodrigo Olguin",
                "12345678-9",
                d2,
                "Guia Turistica");

        empleado operador = new empleado(
                "Cinthya Agatha",
                "12345678-9",
                d3,
                "Operador");

        System.out.println(cliente);

        System.out.println("----------------");

        System.out.println(guia);

        System.out.println("----------------");

        System.out.println(operador);
    }
}