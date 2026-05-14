import java.util.List;

public interface BusquedaService {
    Producto buscarPorId(List<Producto> productos, int id);
    Producto buscarPorNombre(List<Producto> productos, String nombre);
}