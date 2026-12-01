package pg.edu.uce.pa.grupo.u2;

import java.time.LocalDate;
import java.time.LocalDateTime;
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
  
// Pedido-----------------------------------------------------------------------------------------
   /* //Read(buscar)
        Optional<Pedido> pedido1= this.pedidoService.buscarPorId(2);
if(pedido1.isPresent()){
   System.out.println("Pedido encontrado:" + pedido1.get());
  
}else{
    
   System.out.println("Pedido no encontrado");
}

//Insertar 
        Pedido pedido2= new Pedido();
        pedido2.setNumero("PED-001");
       // this.pedidoService.guardar(pedido2);
        System.out.println("Pedido insertado:" + pedido2);


//READ BY NUMBER

Optional<Pedido> pedidoByNumber= this.pedidoService.buscarPorNumero("PED-005");
if(pedidoByNumber.isPresent()){
   System.out.println("Pedido encontrado por número:" + pedidoByNumber.get());
  
}else{
    
   System.out.println("Pedido no encontrado por número");
}*/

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


//READ BY NUMBER

Optional<Cliente> clienteByNumber= this.clienteService.buscarPorNumero("CLIE-001");
if(clienteByNumber.isPresent()){
   System.out.println("Cliente encontrado por número:" + clienteByNumber.get());
  
}else{
    
   System.out.println("Cliente no encontrado por número");
}

//Detalle Pedido----------------------------------------------------------------------------------------
   //Read(buscar)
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


//READ BY NUMBER

Optional<DetallePedido> detallePedidoByNumber= this.detallePedidoService.buscarPorNumero("DetPed-001");
if(detallePedidoByNumber.isPresent()){
   System.out.println("Detalle Pedido encontrado por número:" + detallePedidoByNumber.get());
  
}else{
    
   System.out.println("Detalle pedido no encontrado por número");
}

//Factura-----------------------------------------------------------------------------------------------------------
 /*   //Read(buscar)
        Optional<Factura> factura= this.facturaService.buscarPorId(5);
if(factura.isPresent()){
   System.out.println("factura encontrada:" + factura.get());
  
}else{
    
   System.out.println("Factura no encontrada");
}

//Insertar 
        Factura factura2= new Factura();
        factura2.setNumero("Fac-001");
      // this.facturaService.guardar(factura2);
        System.out.println("Factura insertada:" + factura2);


//READ BY NUMBER

Optional<Factura> facturaByNumber= this.facturaService.buscarPorNumero("Fac-001");
if(facturaByNumber.isPresent()){
   System.out.println("Factura encontrada por número:" + facturaByNumber.get());
  
}else{
    
   System.out.println("Factura no encontrada por número");
}
    */     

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


//READ BY NUMBER

Optional<Pago> pagoByNumber= this.pagoService.buscarPorNumero("Pag-001");
if(pagoByNumber.isPresent()){
   System.out.println("Pago encontrado por número:" + pagoByNumber.get());
  
}else{
    
   System.out.println("Pago no encontrado por número");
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
       this.productoService.guardar(producto2);
        System.out.println("Producto insertado:" + producto2);


//READ BY NUMBER

Optional<Producto> productoByNumber= this.productoService.buscarPorNumero("Prod-001");
if(productoByNumber.isPresent()){
   System.out.println("Producto encontrado por número:" + productoByNumber.get());
  
}else{
    
   System.out.println("Producto no encontrado por número");
}
        

      

        return 0;
    }



}
