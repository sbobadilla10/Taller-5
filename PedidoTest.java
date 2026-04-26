import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.File;

public class PedidoTest {
    @Test
    public void testTotalesYFactura() throws Exception {
        Pedido p = new Pedido("Santiago", "Bogotá");
        p.agregarProducto(new ProductoMenu("H", 10000));
        assertEquals(10000, p.getPrecioNetoPedido());
        assertEquals(1900, p.getPrecioIVAPedido());
        assertEquals(11900, p.getPrecioTotalPedido());

        String f = p.generarTextoFactura();
        assertTrue(f.contains("Santiago"));
        assertTrue(f.contains("Precio Total"));

        File file = new File("test_factura.txt");
        p.guardarFactura(file);
        assertTrue(file.exists());
        file.delete();
    }
}