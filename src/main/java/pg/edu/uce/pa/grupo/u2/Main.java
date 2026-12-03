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
c1.setNumero("002");
c1.setCorreo("ejemplo@uce");
c1.setTelefono("0991579789");

clienteService.guardar(c1);

//Buscar por numero Named Native
 Optional<Cliente> cliente=  clienteService.buscarPorNumeroNamedNative("001");
       
      System.out.println("Cliente Encontrado por número(NamedNative): " + cliente);

         
      //buscar por nombre Named Native

      Optional<Cliente> clienteEncontrado = clienteService.buscarPorCorreoNamedNative("ejemplo@uce");
   System.out.println("Cliente Encontrado por producto(NamedNative): " + clienteEncontrado);

    //buscar por numero Criteria

      Optional<Cliente> clienteEncontradoCriteria = clienteService.buscarPorNumeroCriteria("002");
   System.out.println("Cliente Encontrado por numero(Criteria): " + clienteEncontradoCriteria);

   //buscar todo Filtro completo

   List<Cliente> clientesEncontradosCriteria = clienteService.buscarTodoCriteria("PED-002", "0991579789");
   for(Cliente clientes : clientesEncontradosCriteria){

      System.out.println("Cliente encontrado (CriteriaFiltros): " + clientes);


   }

   //buscar todo Filtro una condicion

    List<Cliente> clientesEncontradosCriteria1 = clienteService.buscarTodoCriteria("PED-002", null);
   for(Cliente clientes : clientesEncontradosCriteria1){

      System.out.println("Cliente encontrado con una condición (CriteriaFiltros): " + clientes);


   }


   //buscar todo Filtro null

   List<Cliente> clientesEncontradosCriteria2 = clienteService.buscarTodoCriteria(null, null);
   for(Cliente clientes : clientesEncontradosCriteria2){

      System.out.println("Cliente encontrado con todo null (CriteriaFiltros): " + clientes);


   }

   


//Detalle Pedido----------------------------------------------------------------------------------------

DetallePedido d1 = new DetallePedido();
d1.setNumero("002");
d1.setIdProducto(2);
d1.setSubtotal(80.00);
detallePedidoService.guardar(d1);

Optional<DetallePedido> detallePedido1 = this.detallePedidoService.buscarPorNumeroNamedNative("001");
System.out.println("Detalle pedido encontrado por número(NamedNative): " + detallePedido1);


Optional<DetallePedido> detallePedido2= this.detallePedidoService.buscarPorProductoIdNamedNative(1);
System.out.println("Detalle pedido encontrado por id producto(NamedNative): " + detallePedido2);



    //buscar por numero Criteria

      Optional<DetallePedido> detalleEncontradoCriteria = detallePedidoService.buscarPorNumeroCriteria("002");
   System.out.println("Cliente Encontrado por numero(Criteria): " + detalleEncontradoCriteria);

   //buscar todo Filtro completo

   List<DetallePedido> detallesEncontrados = detallePedidoService.buscarTodoCriteria("002",2 , 80.00);
   for(DetallePedido detalle : detallesEncontrados){

      System.out.println("Detalle pedido encontrado (CriteriaFiltros): " + detalle);


   }

   //buscar todo Filtro dos condiciones
   List<DetallePedido> detallesEncontrados2 = detallePedidoService.buscarTodoCriteria("002",2 , 0.00);
   for(DetallePedido detalle : detallesEncontrados2){

      System.out.println("Detalle pedido encontrado dos condiciones (CriteriaFiltros): " + detalle);



   }

   //buscar todo Filtro una condicion
   List<DetallePedido> detallesEncontrados3 = detallePedidoService.buscarTodoCriteria("002",0 , 0.00);
   for(DetallePedido detalle : detallesEncontrados3){

      System.out.println("Detalle pedido encontrado una condición (CriteriaFiltros): " + detalle);



   }




   //buscar todo Filtro null

   List<DetallePedido> detallesEncontrados4 = detallePedidoService.buscarTodoCriteria(null,0 , 0.00);
   for(DetallePedido detalle : detallesEncontrados4){

      System.out.println("Detalle pedido encontrado todo null (CriteriaFiltros): " + detalle);



   }


//Factura-----------------------------------------------------------------------------------------------------------
  Factura f1 = new Factura();
  f1.setNumero("002");
  f1.setSubtotal(30.00);
  this.facturaService.guardar(f1);

  Optional<Factura> factura1 = this.facturaService.buscarPorNumeroNamedNative("001");
  System.out.println("Factura encontrada por numero(NamedNative):" + factura1);

  
    //buscar por numero Criteria

      Optional<Factura> facturaEncontradaCriteria = facturaService.buscarPorNumeroCriteria("002");
   System.out.println("Factura Encontrado por numero(Criteria): " + facturaEncontradaCriteria);

   //buscar todo Filtro completo

   List<Factura> facturasEncontradas = facturaService.buscarTodoCriteria("002", 30.00);
   for(Factura factura : facturasEncontradas){

      System.out.println("Factura encontrada (CriteriaFiltros): " + factura);


   }


   //buscar todo Filtro una condicion

   List<Factura> facturasEncontradas1 = facturaService.buscarTodoCriteria("002", 0.00);
   for(Factura factura : facturasEncontradas1){

      System.out.println("Factura encontrada una condición (CriteriaFiltros): " + factura);


   }

   
   //buscar todo Filtro null

  
   List<Factura> facturasEncontradas2 = facturaService.buscarTodoCriteria(null, 0.00);
   for(Factura factura : facturasEncontradas2){

      System.out.println("Factura encontrada todo null (CriteriaFiltros): " + factura);


   }


        

//Pago----------------------------------------------------------------------------------------
 
Pago p1 = new Pago();
  p1.setNumero("002");
  p1.setEstado("pendiente");
  p1.setMonto(40.00);
  this.pagoService.guardar(p1);

  Optional<Pago> pago1 = this.pagoService.buscarPorNumeroNamedNative("001");
  System.out.println("Pago encontrado por numero(NamedNative):" + pago1);

  
    //buscar por numero Criteria

      Optional<Pago> pagoEncontradoCriteria = pagoService.buscarPorNumeroCriteria("002");
   System.out.println("Pago Encontrado por numero(Criteria): " + pagoEncontradoCriteria);


   //buscar todo Filtro completo

   List<Pago> pagosEncontrados = pagoService.buscarTodoCriteria("002", "pendiente", 40.00);
   for(Pago pago : pagosEncontrados){

      System.out.println("Pagos encontrados (CriteriaFiltros): " + pago);


   }


   //buscar todo Filtro dos condiciones

    List<Pago> pagosEncontrados1 = pagoService.buscarTodoCriteria("002", "pendiente", 0.00);
   for(Pago pago : pagosEncontrados1){

      System.out.println("Pagos encontrados dos condiciones (CriteriaFiltros): " + pago);


   }

   //buscar todo Filtro una condicion

    List<Pago> pagosEncontrados2 = pagoService.buscarTodoCriteria("002", null, 0.00);
   for(Pago pago : pagosEncontrados2){

      System.out.println("Pagos encontrados una condición (CriteriaFiltros): " + pago);


   }

   
   //buscar todo Filtro null

     List<Pago> pagosEncontrados3 = pagoService.buscarTodoCriteria(null, null, 0.00);
   for(Pago pago : pagosEncontrados3){

      System.out.println("Pagos encontrados una condición (CriteriaFiltros): " + pago);


   }



        
//Producto---------------------------------------------------------------------------------------
 Producto pro1 = new Producto();
  pro1.setNumero("002");
  pro1.setNombre("Telefono");
  pro1.setPrecio(35.50);
  this.productoService.guardar(pro1);

  Optional<Producto> producto1 = this.productoService.buscarPorNumeroNamedNative("001");
  System.out.println("Producto encontrado por numero(NamedNative):" + producto1);

  Optional<Producto> producto2 = this.productoService.buscarPorNombreNamedNative("Telefono");
    System.out.println("Producto encontrado por nombre(NamedNative):" + producto2);

      
    //buscar por numero Criteria

      Optional<Producto> prodcutoEncontradoCriteria = productoService.buscarPorNumeroCriteria("002");
   System.out.println("Producto Encontrado por numero(Criteria): " + prodcutoEncontradoCriteria);


   //buscar todo Filtro completo

   List<Producto> productos = productoService.buscarTodoCriteria("002", "telefono", 35.50);
   for(Producto producto : productos){

      System.out.println("Productos encontrados (CriteriaFiltros): " + producto);


   }


   //buscar todo Filtro dos condiciones

  
   List<Producto> productos1 = productoService.buscarTodoCriteria("002", "telefono", 0.00);
   for(Producto producto : productos1){

      System.out.println("Productos encontrados dos condiciones (CriteriaFiltros): " + producto);


   }

   //buscar todo Filtro una condicion
   List<Producto> productos2 = productoService.buscarTodoCriteria("002", null, 0.00);
   for(Producto producto : productos2){

      System.out.println("Productos encontrados una condición(CriteriaFiltros): " + producto);


   }

   
   //buscar todo Filtro null

 List<Producto> productos3 = productoService.buscarTodoCriteria(null, null, 0.00);
   for(Producto producto : productos3){

      System.out.println("Productos encontrados ninguna condición(CriteriaFiltros): " + producto);


   }
        
         

      

        return 0;
    }

   }



