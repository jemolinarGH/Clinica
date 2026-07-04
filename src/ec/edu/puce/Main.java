package ec.edu.puce;

import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {


        Queue<Paciente> salaDeEspera = new LinkedList<>();


        Paciente p1 = new Paciente("Ana", "Fiebre alta");
        Paciente p2 = new Paciente("Luis", "Dolor de estómago");
        Paciente p3 = new Paciente("Carlos", "Brazo fracturado");


        salaDeEspera.add(p1);
        salaDeEspera.add(p2);
        salaDeEspera.add(p3);
    }
}