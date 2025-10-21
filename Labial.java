public class Labial extends Producto {
    private String color;
    private String tipo;

    // Constructor vacío
    public Labial() {}

    // Constructor con parámetros (usa super)
    public Labial(String nombre, String marca, double precio, String color, String tipo) {
        super(nombre, marca, precio);
        this.color = color;
        this.tipo = tipo;
    }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    // Método propio
    public void describirLabial() {
        System.out.println(getNombre() + " es un labial de color " + color + " con acabado " + tipo + ".");
    }
}
