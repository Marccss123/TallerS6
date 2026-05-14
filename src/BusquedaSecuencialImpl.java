import java.util.List;

public class BusquedaSecuencialImpl implements BusquedaService {

    @Override
    public Producto buscarPorId(List<Producto> productos, int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p; // Elemento encontrado
            }
        }
        return null; // No encontrado
    }

    @Override
    public Producto buscarPorNombre(List<Producto> productos, String nombre) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }
}