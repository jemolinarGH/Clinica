package ec.edu.puce;

import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {


        Queue<Paciente> salaDeEspera = new LinkedList<>();


        Paciente p1 = new Paciente("Ana",  "Fiebre alta", 20);
        Paciente p2 = new Paciente("Luis", "Dolor de estómago", 22);
        Paciente p3 = new Paciente("Carlos", "Brazo fracturado", 67);
        Paciente p4 = new Paciente("Albert","Fiebre y tos", 96);
        Paciente p5 = new Paciente("Jennifer", "Dolor muscular", 27);

        salaDeEspera.add(p1);
        salaDeEspera.add(p2);
        salaDeEspera.add(p3);
        salaDeEspera.add(p4);
        salaDeEspera.add(p5);

        System.out.println("--- INICIA LA ATENCIÓN MÉDICA ---");

        //El doctor atiende mientras la sala de espera NO esté vacía
        while (!salaDeEspera.isEmpty()) {


            Paciente pacienteAtendido = salaDeEspera.poll();

            // Mostramos los mensajes
            System.out.println("Atendiendo al paciente: " + pacienteAtendido.getNombre() + " (Síntoma: " + pacienteAtendido.getSintoma() + ")");
            System.out.println("Pacientes que siguen esperando su turno: " + salaDeEspera.size());
            System.out.println("-----------------------------------");
        }

        System.out.println("¡Todos los pacientes han sido atendidos!");

    }

}

