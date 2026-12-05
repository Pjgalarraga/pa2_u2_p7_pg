package pg.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.DetallePedido;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.repository.FacturaRepository;
import pg.edu.uce.pa.grupo.u2.pedidos.infraestructure.interceptor.MedirTiempo;

@ApplicationScoped 
@Transactional 
public class FacturaService {

    @Inject 
    private FacturaRepository facturaRepository;

    public void guardar(Factura Factura){

        this.facturaRepository.create(Factura);
        
    }

    @MedirTiempo 
    public Optional<Factura> buscarPorId(Integer id){

        return this.facturaRepository.read(id);

    }

    @MedirTiempo 
    public Optional<Factura> buscarPorNumero(String numero){

        return this.facturaRepository.readByNumber(numero);

    }

    @MedirTiempo 
    public  List<Factura> buscarTodo(){
        return this.facturaRepository.readAll();
    }

    @MedirTiempo 
    public Optional<Factura> buscarPorNumeroNative(String numero){
        return this.facturaRepository.readByNumberNative(numero);
    }

    @MedirTiempo 
      public Optional<Factura> buscarPorNumeroNamed(String numero){
        return this.facturaRepository.readByNumberNamed(numero);
    }

    @MedirTiempo 
        public Optional<Factura> buscarPorNumeroNamedNative(String numero){
        return this.facturaRepository.readByNumberNamedNative(numero);
    }

    @MedirTiempo 
      public Optional<Factura> buscarPorNumeroCriteria(String numero){
        return this.facturaRepository.readByNumberCriteria(numero);
    }

    @MedirTiempo 
    public  List<Factura> buscarTodoCriteria(String numero, Double precioMinimo){
        return  this.facturaRepository.readAllFiltros(numero, precioMinimo);
    }



    @MedirTiempo 
     public  List<Factura> buscarTodoNative(){
        return this.facturaRepository.readAllNative();
    }

    public void actualizar(Factura factura){
        this.facturaRepository.update(factura);
    }

    public void eliminarPorId(Integer id){
        this.facturaRepository.delete(id);
    }

}