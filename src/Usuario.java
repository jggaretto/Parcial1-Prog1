public class Usuario {
    private String nombre;
    private Publicacion[] lista;

    public Usuario(String nombre, Publicacion[] lista) {
        this.nombre = nombre;
        this.lista = lista;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Publicacion[] getLista() {
        return lista;
    }

    public void setLista(Publicacion[] lista) {
        this.lista = lista;
    }

    
    public void mostrarPrestamos() {
        System.out.println("Publicaciones prestadas a " + nombre + ":");
        for (Publicacion p : lista) {
            System.out.println("- " + p.getTitulo());
        }
    }
}
