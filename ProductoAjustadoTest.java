import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ProductoAjustadoTest {
    @Test
    public void testAgregadosYEliminados() {
        ProductoMenu base = new ProductoMenu("Hamburguesa", 10000);
        ProductoAjustado pa = new ProductoAjustado(base);
        Ingrediente queso = new Ingrediente("Queso", 2000);
        Ingrediente tomate = new Ingrediente("Tomate", 1000);
        pa.agregarIngrediente(queso);
        pa.eliminarIngrediente(tomate);

        assertEquals(12000, pa.getPrecio());
        String t = pa.generarTextoFactura();
        assertTrue(t.contains("Queso"));
        assertTrue(t.contains("sin Tomate"));
    }
}