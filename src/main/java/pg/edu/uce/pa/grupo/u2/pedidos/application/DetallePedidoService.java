package pg.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.DetallePedido;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.repository.DetallePedidoRepository;

@ApplicationScoped 
@Transactional 
public class DetallePedidoService {

    @Inject 
    private DetallePedidoRepository detallePedidoRepository;

    public void guardar(DetallePedido detallePedido){
        this.detallePedidoRepository.create(detallePedido);
    }

    public Optional<DetallePedido> buscarPorId(Integer id){
        return this.detallePedidoRepository.read(id);

    }

    public Optional<DetallePedido> buscarPorNumero(String numero){
        return this.detallePedidoRepository.readByNumber(numero);

    }

    public  List<DetallePedido> buscarTodo(){
        return this.detallePedidoRepository.readAll();
    }

    public Optional<DetallePedido> buscarPorNumeroNative(String numero){
        return this.detallePedidoRepository.readByNumberNative(numero);
    }

        public Optional<DetallePedido> buscarPorNumeroNamed(String numero){
        return this.detallePedidoRepository.readByNumberNamed(numero);
    }

    public Optional<DetallePedido> buscarPorProductoIdNamed(int idProducto){
        return this.detallePedidoRepository.readByProductIdNamed(idProducto);
    }

            public Optional<DetallePedido> buscarPorNumeroNamedNative(String numero){
        return this.detallePedidoRepository.readByNumberNamedNative(numero);
    }

    public Optional<DetallePedido> buscarPorProductoIdNamedNative(int idProducto){
        return this.detallePedidoRepository.readByProductIdNamedNative(idProducto);
    }


     public  List<DetallePedido> buscarTodoNative(){
        return this.detallePedidoRepository.readAllNative();
    }

    public void actualizar(DetallePedido detallePedido){

        this.detallePedidoRepository.update(detallePedido);

    }

    public void eliminarPorId(Integer id){
        this.detallePedidoRepository.delete(id);
    }

    

}