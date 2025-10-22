import java.util.Arrays;
import java.util.Comparator;

public class Biblioteca {

    public void ordenarPorAnio(Publicacion[] lista) {
        Arrays.sort(lista, Comparator.comparingInt(Publicacion::getAnioPublicacion).reversed());
    }

    public Publicacion buscarPorTitulo(Publicacion[] lista, String titulo) throws PublicacionNoEncontradaException {
        for (Publicacion p : lista) {
            if (p.getTitulo().equalsIgnoreCase(titulo)) {
                return p;
            }
        }
        throw new PublicacionNoEncontradaException("No se encontró la publicación con título: " + titulo);
    }
}

