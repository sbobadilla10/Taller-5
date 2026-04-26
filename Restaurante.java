import java.util.*;
import java.io.*;

public class Restaurante {
    private Pedido pedidoEnCurso;
    private ArrayList<Pedido> pedidos = new ArrayList<>();

    public Pedido getPedidoEnCurso() { return pedidoEnCurso; }

    public void iniciarPedido(String nombre, String direccion) throws YaHayUnPedidoEnCursoException {
        if (pedidoEnCurso != null) throw new YaHayUnPedidoEnCursoException();
        pedidoEnCurso = new Pedido(nombre, direccion);
    }

    public void agregarProductoAPedido(Producto p) throws NoHayPedidoEnCursoException {
        if (pedidoEnCurso == null) throw new NoHayPedidoEnCursoException();
        pedidoEnCurso.agregarProducto(p);
    }

    public void cerrarYGuardarPedido() throws NoHayPedidoEnCursoException, FileNotFoundException {
        if (pedidoEnCurso == null) throw new NoHayPedidoEnCursoException();
        File f = new File("factura_" + pedidoEnCurso.getIdPedido() + ".txt");
        pedidoEnCurso.guardarFactura(f);
        pedidos.add(pedidoEnCurso);
        pedidoEnCurso = null;
    }
}