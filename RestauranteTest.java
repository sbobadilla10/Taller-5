import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class RestauranteTest {
    @Test
    public void testFlujoYExcepciones() throws Exception {
        Restaurante r = new Restaurante();
        r.iniciarPedido("S", "B");
        assertNotNull(r.getPedidoEnCurso());
        assertThrows(YaHayUnPedidoEnCursoException.class, () -> r.iniciarPedido("X","Y"));
        r.agregarProductoAPedido(new ProductoMenu("H", 1000));
        r.cerrarYGuardarPedido();
        assertNull(r.getPedidoEnCurso());
        assertThrows(NoHayPedidoEnCursoException.class, () -> r.cerrarYGuardarPedido());
    }
}