public class Libro extends Publicacion implements Prestamo {
    private String autor;

    public Libro(String codigo, String titulo, int anioPublicacion, String autor) {
        super(codigo, titulo, anioPublicacion);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    @Override
    public String mostrarDatos() {
        return "Libro: " + getTitulo() + " – Autor: " + autor + " – Año: " + getAnioPublicacion();
    }

    @Override
    public String tipoPrestamo() {
        return "Préstamo por 15 días";
    }
}

