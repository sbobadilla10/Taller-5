import java.util.ArrayList;

public class Combo implements Producto {
    private String nombre;
    private double descuento;
    private ArrayList<Producto> items;

    public Combo(String nombre, double descuento, ArrayList<Producto> items) {
        this.nombre = nombre;
        this.descuento = descuento;
        this.items = items;
    }

    public String getNombre() { return nombre; }

    public int getPrecio() {
        int total = 0;
        for (Producto p : items) total += p.getPrecio();
        return (int)(total * (1 - descuento));
    }

    public String generarTextoFactura() {
        String t = nombre + "\n";
        for (Producto p : items) t += "  " + p.getNombre() + "\n";
        t += "Descuento: " + (int)(descuento * 100) + "%\n";
        t += "Precio: " + getPrecio();
        return t;
    }
}