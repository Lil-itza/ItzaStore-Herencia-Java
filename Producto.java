public class Producto {
    // Atributos privados
    private String nombre;
    private String marca;
    private double precio;
    // Constructor vacío
    public Producto() {}

    // Constructor con parámetros
    public Producto(String nombre, String marca, double precio) {
        this.nombre = nombre;
        this.marca = marca;
        this.precio = precio;
    }
    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    // Método propio
    public void mostrarInfo() {
        System.out.println("Producto: " + nombre + " | Marca: " + marca + " | Precio: $" + precio);
    }
}
