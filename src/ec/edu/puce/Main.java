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

        System.out.println("--- INICIA LA ATENCIÓN MÉDICA ---");

        //El doctor atiende mientras la sala de espera NO esté vacía
        while (!salaDeEspera.isEmpty()) {

            // El comando .poll() saca al primer paciente de la fila para atenderlo
            Paciente pacienteAtendido = salaDeEspera.poll();

            // Mostramos los mensajes que pide tu tarea
            System.out.println("Atendiendo al paciente: " + pacienteAtendido.getNombre() + " (Síntoma: " + pacienteAtendido.getSintoma() + ")");
            System.out.println("Pacientes que siguen esperando su turno: " + salaDeEspera.size());
            System.out.println("-----------------------------------");
        }

        System.out.println("¡Todos los pacientes han sido atendidos!");

    }

}

