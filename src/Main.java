import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Persona abuelo = new Persona("Agustin", "1940", "M");

        ArbolGenealogico arbol = new ArbolGenealogico(abuelo);

        arbol.agregarHijo("Agustin", new Persona("Dairo", "1970", "M"));
        arbol.agregarHijo("Agustin", new Persona("Dariel", "1975", "M"));

        arbol.agregarHijo("Dairo", new Persona("Cesar", "1995", "M"));
        arbol.agregarHijo("Dariel", new Persona("Daniel", "1998", "M"));

        System.out.println("RECORRIDO POR GENERACIONES");
        arbol.recorridoPorGeneraciones();

        List<String> antepasados = new ArrayList<>();

        if (arbol.buscarAntepasados(arbol.raiz, "Cesar", antepasados)) {
            System.out.println("Antepasados de Cesar: " + antepasados);
        }

        System.out.println("Altura del arbol: " + arbol.altura(arbol.raiz));

        System.out.println("Descendientes de Agustin:");
        Persona p = arbol.buscar(arbol.raiz, "Agustin");
        arbol.mostrarDescendientes(p, 1);
    }
}