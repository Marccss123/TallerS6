public class Producto {
    private int id;
    private String nombre;
    private double[] ventasMensuales; // Array de tamaño 3
    private double precio;

    public Producto(int id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.ventasMensuales = new double[3];
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setVenta(int mes, double monto) { this.ventasMensuales[mes] = monto; }

    @Override
    public String toString() {
        return String.format("ID: %d | Nombre: %-10s | Precio: $%.2f | Ventas: [%.2f, %.2f, %.2f]",
                id, nombre, precio, ventasMensuales[0], ventasMensuales[1], ventasMensuales[2]);
    }
}