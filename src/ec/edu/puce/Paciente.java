package ec.edu.puce;

public class Paciente {

    // Atributos
    private String nombre;
    private String sintoma;
    private Integer edad;
    public Paciente(String nombre, String sintoma, Integer edad) {
        this.nombre = nombre;
        this.sintoma = sintoma;
        this.edad = edad;
    }
    // Métodos
    public String getNombre() {
        return nombre;
    }

    public String getSintoma() {
        return sintoma;
    }

    public Integer getEdad() {
        return edad;
    }
}
  