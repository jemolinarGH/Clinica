package ec.edu.puce;

public class Paciente {

    // Atributos
    private String nombre;
    private String sintoma;

    public Paciente(String nombre, String sintoma) {
        this.nombre = nombre;
        this.sintoma = sintoma;
    }
    // Métodos
    public String getNombre() {
        return nombre;
    }

    public String getSintoma() {
        return sintoma;
    }
}
  