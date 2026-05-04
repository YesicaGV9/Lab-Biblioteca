import java.util.*;

public class sistemaBiblioteca {

    // Coleccion 1: catalogo materiale
    private Map<String, material> catalogo = new HashMap<>();

    public void registrarMaterial(material m) {
        // put() si ya existe lo reemplaza
        catalogo.put(m.getCodigo(), m);
        System.out.println("Registrado: " + m.getTitulo());
    }

    public material buscarMaterial(String codigo) {
        // get() null si el código no existe
        return catalogo.get(codigo);
    }

    public void mostrarCatalogo() {
        System.out.println("\n--- Catalogo ---");
        for (Map.Entry<String, material> entrada : catalogo.entrySet()) {
            entrada.getValue().mostrarInfo();
        }
    }

//    coleccion 2 lista de espera
    private Map<String, List<String>> listaEspera = new HashMap<>();

    public void agregarEspera(String codigoMaterial, String usuario) {
        if (!listaEspera.containsKey(codigoMaterial)) {
            listaEspera.put(codigoMaterial, new ArrayList<>());
        }
        // add() agrega al final con orden de llegada
        listaEspera.get(codigoMaterial).add(usuario);
        System.out.println(usuario + " agregado a la espera de "
                + codigoMaterial);
    }

    public String siguienteEnEspera(String codigoMaterial) {
        List<String> lista = listaEspera.get(codigoMaterial);
        if (lista == null || lista.isEmpty()) {
            System.out.println("No hay nadie en espera.");
            return null;
        }

        String siguiente = lista.remove(0);
        System.out.println("Siguiente en espera: " + siguiente);
        return siguiente;
    }

    // coleccion 3 membresias

    private Set<String> miembros = new HashSet<>();

    public boolean registrarMiembro(String usuario) {
        boolean agregado = miembros.add(usuario);
        if (agregado) {
            System.out.println(usuario + " registrado como miembro.");
        } else {
            System.out.println(usuario + " ya tiene membresia activa.");
        }
        return agregado;
    }

    public boolean tieneMembresia(String usuario) {

        return miembros.contains(usuario);
    }

}