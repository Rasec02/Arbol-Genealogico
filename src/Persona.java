import java.util.ArrayList;
import java.util.List;

public class Persona {

    String nombre;
    String fechaNacimiento;
    String genero;
    List<Persona> hijos;

    public Persona(String nombre, String fechaNacimiento, String genero) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
        this.hijos = new ArrayList<>();
    }
}