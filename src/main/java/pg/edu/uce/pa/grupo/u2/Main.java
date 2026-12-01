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


//Cliente ----------------------------------------------------------------------------------------------
   //Read(buscar)
        Optional<Cliente> cliente1= this.clienteService.buscarPorId(5);
if(cliente1.isPresent()){
   System.out.println("Cliente encontrado:" + cliente1.get());
  
}else{
    
   System.out.println("Cliente no encontrado");
}

         
//Insertar 
        Cliente cliente2= new Cliente();
        cliente2.setNumero("CLIE-001");
       // this.clienteService.guardar(cliente2);
        System.out.println("Cliente insertado:" + cliente2);


//READ BY NUMBER Native

Optional<Cliente> clienteByNumber= this.clienteService.buscarPorNumeroNative("CLIE-001");
if(clienteByNumber.isPresent()){
   System.out.println("Cliente encontrado por número(Native):" + clienteByNumber.get());
  
}else{
    
   System.out.println("Cliente no encontrado por número(native)");
}

//Read All Native
List<Cliente> listaClientes = this.clienteService.buscarTodoNative();

for(Cliente cliente:listaClientes){
   System.out.println("Cliente encontrado(native): ");

   System.out.println(cliente);

}


//Detalle Pedido----------------------------------------------------------------------------------------
  /*  //Read(buscar)
        Optional<DetallePedido> detallePedido1= this.detallePedidoService.buscarPorId(5);
if(detallePedido1.isPresent()){
   System.out.println("Cliente encontrado:" + detallePedido1.get());
  
}else{
    
   System.out.println("Detalle pedido no encontrado");
}

//Insertar 
        DetallePedido detallePedido2= new DetallePedido();
        detallePedido2.setNumero("DetPed-002");
       //this.detallePedidoService.guardar(detallePedido2);
        System.out.println("Detalle pedido insertado:" + detallePedido2);

*/
//READ BY NUMBER Native

Optional<DetallePedido> detallePedidoByNumber= this.detallePedidoService.buscarPorNumeroNative("DetPed-002");
if(detallePedidoByNumber.isPresent()){
   System.out.println("Detalle Pedido encontrado por número(Native):" + detallePedidoByNumber.get());
  
}else{
    
   System.out.println("Detalle pedido no encontrado por número(Native)");
}

//Read All Native
List<DetallePedido> listaDetalles = this.detallePedidoService.buscarTodoNative();

for(DetallePedido pedidos:listaDetalles){
   System.out.println("Detalle Pedido encontrado(native): ");

   System.out.println(pedidos);

}

//Factura-----------------------------------------------------------------------------------------------------------
   /*  //Read(buscar)
        Optional<Factura> factura= this.facturaService.buscarPorId(5);
if(factura.isPresent()){
   System.out.println("factura encontrada:" + factura.get());
  
}else{
    
   System.out.println("Factura no encontrada");
}
 */
//Insertar 
        Factura factura2= new Factura();
        factura2.setNumero("Fac-002");
      // this.facturaService.guardar(factura2);
        System.out.println("Factura insertada:" + factura2);


//READ BY NUMBER Native

Optional<Factura> facturaByNumber= this.facturaService.buscarPorNumeroNative("Fac-002");
if(facturaByNumber.isPresent()){
   System.out.println("Factura encontrada por número(Native):" + facturaByNumber.get());
  
}else{
    
   System.out.println("Factura no encontrada por número(Native)");
}

//Read All Native
List<Factura> listaFacturas = this.facturaService.buscarTodoNative();

for(Factura factura:listaFacturas){
   System.out.println("Factura encontrada(native): ");

   System.out.println(factura);

}
        

//Pago----------------------------------------------------------------------------------------
  //Read(buscar)
        Optional<Pago> pago= this.pagoService.buscarPorId(5);
if(pago.isPresent()){
   System.out.println("pago encontrado:" + pago.get());
  
}else{
    
   System.out.println("pago no encontrado");
}

//Insertar 
        Pago pago2= new Pago();
        pago2.setNumero("Pag-001");
       //this.pagoService.guardar(pago2);
        System.out.println("Pago insertado:" + pago2);


//READ BY NUMBER Native

Optional<Pago> pagoByNumber= this.pagoService.buscarPorNumeroNative("Pag-001");
if(pagoByNumber.isPresent()){
   System.out.println("Pago encontrado por número(Native):" + pagoByNumber.get());
  
}else{
    
   System.out.println("Pago no encontrado por número(Native)");
}


//Read All Native
List<Pago> listaPagos = this.pagoService.buscarTodoNative();

for(Pago pagos:listaPagos){
   System.out.println("Pago encontrado(native): ");

   System.out.println(pagos);

}

//Producto---------------------------------------------------------------------------------------
 //Read(buscar)
        Optional<Producto> producto= this.productoService.buscarPorId(5);
if(producto.isPresent()){
   System.out.println("proucto encontrado:" + producto.get());
  
}else{
    
   System.out.println("Producto no encontrado");
}

//Insertar 
        Producto producto2= new Producto();
        producto2.setNumero("Prod-001");
       //this.productoService.guardar(producto2);
        System.out.println("Producto insertado:" + producto2);


//READ BY NUMBER NATIVE

Optional<Producto> productoByNumber= this.productoService.buscarPorNumeroNative("Prod-001");
if(productoByNumber.isPresent()){
   System.out.println("Producto encontrado por número(Native):" + productoByNumber.get());
  
}else{
    
   System.out.println("Producto no encontrado por número(Native)");
}


//Read All Native
List<Producto> listaProductos = this.productoService.buscarTodoNative();

for(Producto productos:listaProductos){
   System.out.println("Producto encontrado(native): ");

   System.out.println(productos);

}



         

      

        return 0;
    }



}
