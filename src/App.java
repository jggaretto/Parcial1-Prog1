public class App {
    public static void main(String[] args) {
        
        Libro libro1 = new Libro("J2611", "Cuentos Magicos", 2025, "Juan Cruz Garetto");
        Libro libro2 = new Libro("J2612", "Cuentos de Terror", 2025, "Juan Cruz Garetto");
        Revista revista1 = new Revista("C2611", "Terror Oscuro", 2024, 58);
        Revista revista2 = new Revista("C2611", "Fantasia Magica", 2022, 41);

        // herencia + polimorfismo + interfaz
        Publicacion[] publicaciones = { libro1, libro2, revista1, revista2 };
        for (Publicacion p : publicaciones) {
            System.out.println(p.mostrarDatos());
            if (p instanceof Prestamo) {
                System.out.println(((Prestamo) p).tipoPrestamo());
            }
            System.out.println();
        }

        // Ordenar publicaciones
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.ordenarPorAnio(publicaciones);
        System.out.println("Publicaciones ordenadas por año (descendente):");
        for (Publicacion p : publicaciones) {
            System.out.println(p.mostrarDatos());
        }

        // Buscar publicación
        try {
            Publicacion encontrada = biblioteca.buscarPorTitulo(publicaciones, "Fantasia Magica");
            System.out.println("\nBúsqueda exitosa: " + encontrada.mostrarDatos());
        } catch (PublicacionNoEncontradaException e) {
            System.out.println(e.getMessage());
        }

        // Composición: usuario con publicaciones prestadas
        Usuario usuario1 = new Usuario("Juan Garetto", new Publicacion[] { libro1, revista1 });
        System.out.println();
        usuario1.mostrarPrestamos();
    }
}

