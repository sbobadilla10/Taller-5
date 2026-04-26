import java.util.*;
import java.io.*;

public class Pedido {
    private static int contador = 0;
    private int id;
    private String nombre;
    private String direccion;
    private ArrayList<Producto> productos = new ArrayList<>();
    private final double IVA = 0.19;

    public Pedido(String nombre, String direccion) {
        contador++;
        this.id = contador;
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public int getIdPedido() { return id; }

    public void agregarProducto(Producto p) { productos.add(p); }

    public int getPrecioNetoPedido() {
        int total = 0;
        for (Producto p : productos) total += p.getPrecio();
        return total;
    }

    public int getPrecioIVAPedido() {
        return (int)(getPrecioNetoPedido() * IVA);
    }

    public int getPrecioTotalPedido() {
        return getPrecioNetoPedido() + getPrecioIVAPedido();
    }

    public String generarTextoFactura() {
        String f = "Cliente: " + nombre + "\n";
        f += "Dirección: " + direccion + "\n----------------\n";
        for (Producto p : productos) f += p.generarTextoFactura() + "\n";
        f += "----------------\n";
        f += "Precio Neto: " + getPrecioNetoPedido() + "\n";
        f += "IVA: " + getPrecioIVAPedido() + "\n";
        f += "Precio Total: " + getPrecioTotalPedido();
        return f;
    }

    public void guardarFactura(File f) throws FileNotFoundException {
        PrintWriter pw = new PrintWriter(f);
        pw.println(generarTextoFactura());
        pw.close();
    }
}