public class Producto {
    private String nombre;
    private double precio;
 
    public Producto(String nombre, double precio) {
        if (precio <= 0) {
            throw new ProductoInvalidoException(
                "El precio debe ser mayor que cero. Se recibió: " + precio
            );
        }
        this.nombre = nombre;
        this.precio = precio;
}
        public String getNombre() {
             return nombre; }

    
        public double getPrecio() {
             return precio; 
            }
        }