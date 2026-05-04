public class Main {

    public static void main(String[] args) {

        sistemaBiblioteca sistema = new sistemaBiblioteca();

        // 1 Crear y registra
        libro libro1 = new libro("BK-001", "Clean Code", 2008,
                "Robert C. Martin", "978-0132350884");
        libro libro2 = new libro("BK-002", "El Quijote", 1605,
                "Miguel de Cervantes", "978-8491050");
        revista rev1 = new revista("RV-001", "Nature", 2024, 610,
                "Ciencias");
        revista rev2 = new revista("RV-002", "Byte Magazine", 2023, 42,
                "Tecnologia");

        sistema.registrarMaterial(libro1);
        sistema.registrarMaterial(libro2);
        sistema.registrarMaterial(rev1);
        sistema.registrarMaterial(rev2);

        // Muestra todo
        sistema.mostrarCatalogo();

        // Buscar existente -inexistente
        material encontrado = sistema.buscarMaterial("BK-001");
        if (encontrado != null) encontrado.mostrarInfo();

        material noExiste = sistema.buscarMaterial("XYZ-999");
        System.out.println("Buscar XYZ-999: " + noExiste);

        // Lista de espera
        libro1.setDisponible(false);   // Marcarlo como prestado

        sistema.agregarEspera("BK-001", "Ana");
        sistema.agregarEspera("BK-001", "Luis");
        sistema.agregarEspera("BK-001", "Maria");

        // salir en orden
        sistema.siguienteEnEspera("BK-001");
        sistema.siguienteEnEspera("BK-001");

        //  membresias
        sistema.registrarMiembro("Carlos");
        sistema.registrarMiembro("Diana");
        sistema.registrarMiembro("Elena");

        // Intentar duplicaod
        boolean duplicado = sistema.registrarMiembro("Carlos");
        System.out.println("¿Carlos era nuevo? " + duplicado);

        // revisar  membresia
        System.out.println("¿Diana tiene membresia? "
                + sistema.tieneMembresia("Diana"));
        System.out.println("¿Pedro tiene membresia? "
                + sistema.tieneMembresia("Pedro"));
    }
}
