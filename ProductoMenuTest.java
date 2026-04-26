import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ProductoMenuTest {
    @Test
    public void testPrecioYTexto() {
        ProductoMenu p = new ProductoMenu("Hamburguesa", 15000);
        assertEquals(15000, p.getPrecio());
        String t = p.generarTextoFactura();
        assertTrue(t.contains("Hamburguesa"));
        assertTrue(t.contains("15000"));
    }
}