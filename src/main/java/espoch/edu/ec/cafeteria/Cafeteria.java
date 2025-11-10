

package espoch.edu.ec.cafeteria;

import espoch.edu.ec.cafeteria.Clases.Cliente;
import espoch.edu.ec.cafeteria.Clases.Factura;
import espoch.edu.ec.cafeteria.Clases.ItemPedido;
import espoch.edu.ec.cafeteria.Clases.Pedido;
import espoch.edu.ec.cafeteria.Clases.Promocion;
import espoch.edu.ec.cafeteria.enumeracion.EstadoPedido;
import espoch.edu.ec.cafeteria.enumeracion.MetodoPago;
import espoch.edu.ec.cafeteria.enumeracion.Tallas;


public class Cafeteria {

    public static void main(String[] args) {
        
        Promocion promocionDia=new Promocion(1, "Cupon del día", "Latte", Tallas.MEDIANO, true, 0.15, "14/10/2025");
        
        
        Cliente clienteUno=new Cliente("Ana", "001", "La florida");
        Pedido pedidoUno=new Pedido(EstadoPedido.CREADO);
        pedidoUno.fecha="14/10/2025";
        
        ItemPedido item1PedidoUno=new ItemPedido("Latte", Tallas.MEDIANO);
        item1PedidoUno.agregarExtra("Avena"); 
        item1PedidoUno.precio=3.5;
        
        item1PedidoUno.aplicarPromocion(promocionDia, clienteUno);
        
        System.out.println(item1PedidoUno.toString());

        ItemPedido item2PedidoUno=new ItemPedido("Expreso", Tallas.PEQUEÑO);
        item2PedidoUno.agregarExtra("Pedro");
        item2PedidoUno.precio=2.5;
     
        System.out.println(item2PedidoUno.toString());
  
        pedidoUno.agregarItems(item1PedidoUno);
        pedidoUno.agregarItems(item2PedidoUno);
        
        double total1=pedidoUno.calcTotal();        
        System.out.println(total1);
        
        pedidoUno.calcDescuento(0.15);
        
        
        
        
        //Cambiar estado pedido
        pedidoUno.cambiarEstado(EstadoPedido.PREPARANDO);
        pedidoUno.cambiarEstado(EstadoPedido.LISTO);
        pedidoUno.añadirObservacion("Latte con avena, expresso pequeño");
        pedidoUno.cambiarEstado(EstadoPedido.ENTREGADO);
        
        
        
        System.out.println(pedidoUno.toString());
        
        //Agregar pedido 2 (Andres)
        Cliente clienteDos=new Cliente("Andres", "002", "Las Americas");
        Pedido pedidoDos=new Pedido(EstadoPedido.CREADO);
        pedidoUno.fecha="14/10/2025";
        
        ItemPedido item1PedidoDos=new ItemPedido("Chocolate caliente", Tallas.GRANDE);
        item1PedidoDos.agregarExtra("Galleta de avena");
        
        pedidoDos.agregarItems(item1PedidoDos);
        
        pedidoDos.cambiarEstado(EstadoPedido.PREPARANDO);
        item1PedidoDos.cambiarTalla(Tallas.MEDIANO, pedidoDos.estadoPedido);
        pedidoDos.cancelar("Cliente cambió de idea");
        
        //Pedido 3 
        Cliente clienteTres=new Cliente("Marta", "003", "Jose Loor");
        Pedido pedidoTres=new Pedido(EstadoPedido.CREADO);
        pedidoUno.fecha="14/10/2025";
        
        ItemPedido item1PedidoTres=new ItemPedido("Capuchino", Tallas.PEQUEÑO);
        item1PedidoTres.precio=2.5;
        pedidoTres.agregarItems(item1PedidoTres);
        ItemPedido item2PedidoTres=new ItemPedido("Capuchino", Tallas.PEQUEÑO);
        item2PedidoTres.precio=2.5;
        pedidoTres.agregarItems(item2PedidoTres);
        pedidoTres.añadirObservacion("Sin trazas de nueces");
        
        pedidoTres.calcTotal();
        
        Factura facturaUno=new Factura(MetodoPago.EFECTIVO);
        facturaUno.generarFactura(pedidoTres, clienteTres);
        
        
        
        facturaUno.imprimirFactura();
       
    }
    
    
}
