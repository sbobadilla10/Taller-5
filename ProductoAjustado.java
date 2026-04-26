import java.util.ArrayList;

public class ProductoAjustado implements Producto {
    private ProductoMenu base;
    private ArrayList<Ingrediente> agregados = new ArrayList<>();
    private ArrayList<Ingrediente> eliminados = new ArrayList<>();

    public ProductoAjustado(ProductoMenu base) {
        this.base = base;
    }

    public String getNombre() { return base.getNombre(); }

    public void agregarIngrediente(Ingrediente i) { agregados.add(i); }
    public void eliminarIngrediente(Ingrediente i) { eliminados.add(i); }

    public int getPrecio() {
        int total = base.getPrecio();
        for (Ingrediente i : agregados) total += i.getCostoAdicional();
        return total;
    }

    public String generarTextoFactura() {
        String t = base.getNombre();
        for (Ingrediente i : eliminados) t += "\n  - sin " + i.getNombre();
        for (Ingrediente i : agregados) t += "\n  + " + i.getNombre();
        t += "\n  Precio: " + getPrecio();
        return t;
    }
}