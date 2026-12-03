package pg.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Pago;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.repository.PagoRepository;

@ApplicationScoped 
@Transactional 
public class PagoService {

    @Inject 
    private PagoRepository pagoRepository;

    public void guardar(Pago pago){
        this.pagoRepository.create(pago);
    }

    public Optional<Pago> buscarPorId(Integer id){
        return this.pagoRepository.read(id);
    }

     public Optional<Pago> buscarPorNumero(String numero){
        return this.pagoRepository.readByNumber(numero);
    }

    public  List<Pago> buscarTodo(){
        return this.pagoRepository.readAll();
    }

    public Optional<Pago> buscarPorNumeroNative(String numero){
        return this.pagoRepository.readByNumberNative(numero);
    }

     public Optional<Pago> buscarPorNumeroNamed(String numero){
        return this.pagoRepository.readByNumberNamed(numero);
    }

      public Optional<Pago> buscarPorNumeroNamedNative(String numero){
        return this.pagoRepository.readByNumberNamedNative(numero);
    }

      public Optional<Pago> buscarPorNumeroCriteria(String numero){
        return this.pagoRepository.readByNumberCriteria(numero);
    }

    public  List<Pago> buscarTodoCriteria(String numero, String estado, Double precioMinimo){
        return  this.pagoRepository.readAllFiltros(numero, estado, precioMinimo);
    }



     public  List<Pago> buscarTodoNative(){
        return this.pagoRepository.readAllNative();
    }
    


    public void actualizar(Pago pago){
        this.pagoRepository.update(pago);
    }

    public void eliminarPorId(Integer id){
        this.pagoRepository.delete(id);

    }

}