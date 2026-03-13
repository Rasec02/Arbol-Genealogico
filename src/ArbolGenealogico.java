import java.util.*;

public class ArbolGenealogico {

    Persona raiz;

    public ArbolGenealogico(Persona raiz) {
        this.raiz = raiz;
    }

    public Persona buscar(Persona nodo, String nombre) {

        if (nodo.nombre.equals(nombre)) {
            return nodo;
        }

        for (Persona hijo : nodo.hijos) {
            Persona encontrado = buscar(hijo, nombre);

            if (encontrado != null) {
                return encontrado;
            }
        }

        return null;
    }

    public void agregarHijo(String nombrePadre, Persona hijo) {

        Persona padre = buscar(raiz, nombrePadre);

        if (padre != null) {
            padre.hijos.add(hijo);
        } else {
            System.out.println("Padre no encontrado");
        }
    }

    public boolean buscarAntepasados(Persona nodo, String nombre, List<String> camino) {

        if (nodo.nombre.equals(nombre)) {
            return true;
        }

        for (Persona hijo : nodo.hijos) {

            if (buscarAntepasados(hijo, nombre, camino)) {
                camino.add(nodo.nombre);
                return true;
            }
        }

        return false;
    }

    public void mostrarDescendientes(Persona nodo, int nivel) {

        for (Persona hijo : nodo.hijos) {

            System.out.println("Generacion " + nivel + ": " + hijo.nombre);

            mostrarDescendientes(hijo, nivel + 1);
        }
    }

    public boolean eliminarRama(Persona nodo, String nombre) {

        Iterator<Persona> it = nodo.hijos.iterator();

        while (it.hasNext()) {

            Persona hijo = it.next();

            if (hijo.nombre.equals(nombre)) {
                it.remove();
                return true;
            }

            if (eliminarRama(hijo, nombre)) {
                return true;
            }
        }

        return false;
    }

    public int altura(Persona nodo) {

        if (nodo.hijos.isEmpty()) {
            return 1;
        }

        int max = 0;

        for (Persona hijo : nodo.hijos) {

            int h = altura(hijo);

            if (h > max) {
                max = h;
            }
        }

        return max + 1;
    }

    public void recorridoPorGeneraciones() {

        Queue<Persona> cola = new LinkedList<>();
        cola.add(raiz);

        int nivel = 1;

        while (!cola.isEmpty()) {

            int size = cola.size();

            System.out.println("Generacion " + nivel);

            for (int i = 0; i < size; i++) {

                Persona actual = cola.poll();

                System.out.println(actual.nombre);

                for (Persona hijo : actual.hijos) {
                    cola.add(hijo);
                }
            }

            nivel++;
        }
    }
}