package pg.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;
import pg.edu.uce.pa.grupo.u2.pedidos.infraestructure.interceptor.MedirTiempo;

@ApplicationScoped 
@Transactional 
public class ProductoService {

    @Inject 
    ProductoRepository productoRepository;

    public void guardar(Producto producto){
        this.productoRepository.create(producto);
    }

    @MedirTiempo 
    public Optional<Producto> buscarPorId(Integer id){
        return  this.productoRepository.read(id);
    }

    @MedirTiempo 
    public Optional<Producto> buscarPorNumero(String numero){
        return  this.productoRepository.readByNumber(numero);
    }


    @MedirTiempo 
    public  List<Producto> buscarTodo(){
        return this.productoRepository.readAll();
    }

    @MedirTiempo 
    public Optional<Producto> buscarPorNumeroNative(String numero){
        return this.productoRepository.readByNumberNative(numero);
    }

    @MedirTiempo 
     public Optional<Producto> buscarPorNumeroNamed(String numero){
        return this.productoRepository.readByNumberNamed(numero);
    }

    @MedirTiempo 
     public Optional<Producto> buscarPorNombreNamed(String nombre){
        return this.productoRepository.readByNameNamed(nombre);
    }

    @MedirTiempo 
     public Optional<Producto> buscarPorNumeroNamedNative(String numero){
        return this.productoRepository.readByNumberNamedNative(numero);
    }


    @MedirTiempo 
     public Optional<Producto> buscarPorNombreNamedNative(String nombre){
        return this.productoRepository.readByNameNamedNative(nombre);
    }


    @MedirTiempo 
         public Optional<Producto> buscarPorNumeroCriteria(String numero){
        return this.productoRepository.readByNumberCriteria(numero);
    }

    @MedirTiempo 
     public  List<Producto> buscarTodoCriteria(String numero, String producto, double precioMinimo){
        return this.productoRepository.readAllFiltros(numero, producto, precioMinimo);
    }

    @MedirTiempo 
     public  List<Producto> buscarTodoNative(){
        return this.productoRepository.readAllNative();
    }

    public void actualizar(Producto producto){

        this.productoRepository.update(producto);

    }

    public void eliminarPorId(Integer id){
        this.productoRepository.delete(id);
    }

}