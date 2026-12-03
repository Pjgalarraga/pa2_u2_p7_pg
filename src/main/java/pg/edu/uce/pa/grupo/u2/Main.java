package pg.edu.uce.pa.grupo.u2;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import pg.edu.uce.pa.grupo.u2.pedidos.application.ClienteService;
import pg.edu.uce.pa.grupo.u2.pedidos.application.DetallePedidoService;
import pg.edu.uce.pa.grupo.u2.pedidos.application.FacturaService;
import pg.edu.uce.pa.grupo.u2.pedidos.application.PagoService;
import pg.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import pg.edu.uce.pa.grupo.u2.pedidos.application.ProductoService;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.DetallePedido;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Pago;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;

@QuarkusMain 
public class Main implements QuarkusApplication {

    @Inject 
    private PedidoService pedidoService;
     @Inject 
    private ClienteService clienteService;

    @Inject 
    private DetallePedidoService detallePedidoService;

    @Inject 
    private FacturaService facturaService;

    @Inject 
    private PagoService pagoService;

    @Inject 
    private ProductoService productoService;

    public static void main(String... args) {

        io.quarkus.runtime.Quarkus.run(Main.class, args);

    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Hello, Quarkus!");
  
/* 
        //Read(buscar)
        Optional<Pedido> pedido1= this.pedidoService.buscarPorId(2);
if(pedido1.isPresent()){
   System.out.println("Pedido encontrado:" + pedido1.get());
  
}else{
    
   System.out.println("Pedido no encontrado");
}

//Insertar 
        Pedido pedido2= new Pedido();
        pedido2.setNumero("PED-001");
        //this.pedidoService.guardar(pedido2);
        System.out.println("Pedido insertado:" + pedido2);


//READ BY NUMBER

Optional<Pedido> pedidoByNumber= this.pedidoService.buscarPorNumero("PED-008");
if(pedidoByNumber.isPresent()){
   System.out.println("Pedido encontrado por número:" + pedidoByNumber.get());
  
}else{
    
   System.out.println("Pedido no encontrado por número");
}*/

//Read All Native
List<Pedido> listaPedidos = this.pedidoService.buscarTodoNative();

for(Pedido pedidos:listaPedidos){
   System.out.println("Pedido encontrado(native): ");

   System.out.println(pedidos);

}
 Pedido pedido2 = new Pedido();
        pedido2.setNumero("PED-002");
        pedido2.setProducto("telefono");
        pedido2.setPrecio(100.00);

      pedidoService.guardar(pedido2);

//Buscar por numero Named
 Optional<Pedido> pedidoEncontrado=  pedidoService.buscarPorNumeroNamed("PED-001");
       
      System.out.println("Pedido Encontrado por número(Named): " + pedidoEncontrado);

         
      //buscar por producto Named

      Optional<Pedido> pedidoEncontrado2 = pedidoService.buscarPorProductoNamed("Laptop");
   System.out.println("Pedido Encontrado por producto(Named): " + pedidoEncontrado2);

     //BuscarPorNumeroNamedNative
      Optional<Pedido> pedidoEncontrado3=  pedidoService.buscarPorNumeroNamedNative("PED-001");
       
      System.out.println("Pedido Encontrado por número(NamedNative): " + pedidoEncontrado3);

            //buscar por producto NamedNative

      Optional<Pedido> pedidoEncontrado4 = pedidoService.buscarPorProductoNamedNative("Laptop");
   System.out.println("Pedido Encontrado por producto(NamedNative): " + pedidoEncontrado4);
       
      //buscar por numero Criteria

      Optional<Pedido> pedidoEncontrado5 = pedidoService.buscarPorNumeroCriteria("PED-001");
   System.out.println("Pedido Encontrado por numero(Criteria): " + pedidoEncontrado5);

   //buscar todo Filtro completo

   List<Pedido> pedidosEncontrados = pedidoService.buscarTodoCriteria("PED-002", "telefono", 100.00);
   for(Pedido pedido : pedidosEncontrados){

      System.out.println("Pedido encontrado (CriteriaFiltros): " + pedido);


   }

   //buscar todo Filtro una condicion

   List<Pedido> pedidosEncontrados1 = pedidoService.buscarTodoCriteria("PED-002", null, 0);
   for(Pedido pedido : pedidosEncontrados1){

      System.out.println("Pedido encontrado (CriteriaFiltros): " + pedido);


   }


   //buscar todo Filtro dos condicion

   List<Pedido> pedidosEncontrados2 = pedidoService.buscarTodoCriteria("PED-002", "telefono", 0);
   for(Pedido pedido : pedidosEncontrados2){

      System.out.println("Pedido encontrado (CriteriaFiltros): " + pedido);


   }


   //buscar todo Filtro null

   List<Pedido> pedidosEncontrados3 = pedidoService.buscarTodoCriteria(null, null, 0);
   for(Pedido pedido : pedidosEncontrados3){

      System.out.println("Pedido encontrado (CriteriaFiltros): " + pedido);


   }


   //Cliente ----------------------------------------------------------------------------------------------
 
Cliente c1 = new Cliente();
c1.setNumero("001");
c1.setCorreo("ejemplo@uce");

clienteService.guardar(c1);

//Buscar por numero Named Native
 Optional<Cliente> cliente=  clienteService.buscarPorNumeroNamedNative("001");
       
      System.out.println("Cliente Encontrado por número(NamedNative): " + cliente);

         
      //buscar por nombre Named Native

      Optional<Cliente> clienteEncontrado = clienteService.buscarPorCorreoNamedNative("ejemplo@uce");
   System.out.println("Cliente Encontrado por producto(NamedNative): " + clienteEncontrado);


//Detalle Pedido----------------------------------------------------------------------------------------

DetallePedido d1 = new DetallePedido();
d1.setNumero("001");
d1.setIdProducto(1);
detallePedidoService.guardar(d1);

Optional<DetallePedido> detallePedido1 = this.detallePedidoService.buscarPorNumeroNamedNative("001");
System.out.println("Detalle pedido encontrado por número(NamedNative): " + detallePedido1);


Optional<DetallePedido> detallePedido2= this.detallePedidoService.buscarPorProductoIdNamedNative(1);
System.out.println("Detalle pedido encontrado por id producto(NamedNative): " + detallePedido2);

//Factura-----------------------------------------------------------------------------------------------------------
  Factura f1 = new Factura();
  f1.setNumero("001");
  this.facturaService.guardar(f1);

  Optional<Factura> factura1 = this.facturaService.buscarPorNumeroNamedNative("001");
  System.out.println("Factura encontrada por numero(NamedNative):" + factura1);

        

//Pago----------------------------------------------------------------------------------------
 
Pago p1 = new Pago();
  p1.setNumero("001");
  this.pagoService.guardar(p1);

  Optional<Pago> pago1 = this.pagoService.buscarPorNumeroNamedNative("001");
  System.out.println("Pago encontrado por numero(NamedNative):" + pago1);

        
//Producto---------------------------------------------------------------------------------------
 Producto pro1 = new Producto();
  pro1.setNumero("001");
  pro1.setNombre("Telefono");
  this.productoService.guardar(pro1);

  Optional<Producto> producto1 = this.productoService.buscarPorNumeroNamedNative("001");
  System.out.println("Producto encontrado por numero(NamedNative):" + producto1);

  Optional<Producto> producto2 = this.productoService.buscarPorNombreNamedNative("Telefono");
    System.out.println("Producto encontrado por nombre(NamedNative):" + producto2);

        
         

      

        return 0;
    }



}
