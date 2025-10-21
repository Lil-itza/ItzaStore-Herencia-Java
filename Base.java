public class Base extends Producto {
    private String tono;
    private String cobertura;

    // Constructor vacío
    public Base() {}

    // Constructor con parámetros (usa super)
    public Base(String nombre, String marca, double precio, String tono, String cobertura) {
        super(nombre, marca, precio);
        this.tono = tono;
        this.cobertura = cobertura;
    }

    public String getTono() { return tono; }
    public void setTono(String tono) { this.tono = tono; }

    public String getCobertura() { return cobertura; }
    public void setCobertura(String cobertura) { this.cobertura = cobertura; }

    // Método propio
    public void describirBase() {
        System.out.println(getNombre() + " es una base tono " + tono + " con cobertura " + cobertura + ".");
    }
}
