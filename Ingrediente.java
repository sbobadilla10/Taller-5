public class Ingrediente {
    private String nombre;
    private int costo;

    public Ingrediente(String nombre, int costo) {
        this.nombre = nombre;
        this.costo = costo;
    }

    public String getNombre() { return nombre; }
    public int getCostoAdicional() { return costo; }
}