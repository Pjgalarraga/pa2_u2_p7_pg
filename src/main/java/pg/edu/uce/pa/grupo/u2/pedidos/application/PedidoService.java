package pg.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import pg.edu.uce.pa.grupo.u2.pedidos.infraestructure.interceptor.MedirTiempo;

@ApplicationScoped 
@Transactional 
public class PedidoService {

    @Inject 
    private PedidoRepository pedidoRepository;

    public void guardar(Pedido pedido){
        this.pedidoRepository.create(pedido);
    }

    public Optional<Pedido> buscarPorId(Integer id){
        
        return this.pedidoRepository.read(id);
    }

      public Optional<Pedido> buscarPorNumero(String numero){
        
        return this.pedidoRepository.readByNumber(numero);
    }

    @MedirTiempo 
    public  List<Pedido> buscarTodo(){
        return this.pedidoRepository.readAll();
    }

    @MedirTiempo 
    public Optional<Pedido> buscarPorNumeroNative(String numero){
        return this.pedidoRepository.readByNumberNative(numero);
    }

    @MedirTiempo 
     public  List<Pedido> buscarTodoNative(){
        return this.pedidoRepository.readAllNative();
    }

    @MedirTiempo 
       public Optional<Pedido> buscarPorNumeroNamed(String numero){
        return this.pedidoRepository.readByNumberNamed(numero);
    }

    @MedirTiempo 
     public Optional<Pedido> buscarPorProductoNamed(String producto){
        return this.pedidoRepository.readByProductNamed(producto);
    }



    @MedirTiempo 
     public Optional<Pedido> buscarPorNumeroNamedNative(String numero){
        return this.pedidoRepository.readByNumberNamedNative(numero);
    }


    @MedirTiempo 
     public Optional<Pedido> buscarPorProductoNamedNative(String producto){
        return this.pedidoRepository.readByProductNamedNative(producto);
    }

    @MedirTiempo 
     public Optional<Pedido> buscarPorNumeroCriteria(String numero){
        return this.pedidoRepository.readByNumberCriteria(numero);
    }


    @MedirTiempo 
     public  List<Pedido> buscarTodoCriteria(String numero, String producto, double precioMinimo){
        return this.pedidoRepository.readAllFiltros(numero, producto, precioMinimo);
    }




    
    public void actualizar(Pedido pedido){
        this.pedidoRepository.update(pedido);
    }

    public void eliminar(Integer id){
        this.pedidoRepository.delete(id);
    }


}