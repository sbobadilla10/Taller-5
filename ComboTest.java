import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;

public class ComboTest {
    @Test
    public void testPrecioDescuento() {
        Producto p1 = new ProductoMenu("H", 10000);
        Producto p2 = new ProductoMenu("P", 5000);
        ArrayList<Producto> items = new ArrayList<>();
        items.add(p1); items.add(p2);
        Combo c = new Combo("Combo1", 0.1, items);
        assertEquals(13500, c.getPrecio());
    }
}