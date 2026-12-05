package pg.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;
import pg.edu.uce.pa.grupo.u2.pedidos.infraestructure.interceptor.MedirTiempo;
import pg.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository.ClienteRepositoryImpl;

@ApplicationScoped 
@Transactional 
public class ClienteService {

    @Inject 
    ClienteRepository clienteRepository;

    public void guardar(Cliente cliente){
        this.clienteRepository.create(cliente);
        
    }

    @MedirTiempo 
    public Optional<Cliente> buscarPorId(Integer id){

        return this.clienteRepository.read(id);

    }

    @MedirTiempo 
    public  Optional <Cliente> buscarPorNumero(String numero){
        return this.clienteRepository.readByNumber(numero);
    }


    @MedirTiempo 
    public  List<Cliente> buscarTodo(){
        return this.clienteRepository.readAll();
    }

    @MedirTiempo 
    public Optional<Cliente> buscarPorNumeroNative(String numero){
        return this.clienteRepository.readByNumberNative(numero);
    }

    @MedirTiempo 
        public Optional<Cliente> buscarPorNumeroNamed(String numero){
        return this.clienteRepository.readByNumberNamed(numero);
    }

    @MedirTiempo 
        public Optional<Cliente> buscarPorCorreoNamed(String correo){
        return this.clienteRepository.readByNumberNamed(correo);
    }

    @MedirTiempo 
        public Optional<Cliente> buscarPorNumeroNamedNative(String numero){
        return this.clienteRepository.readByNumberNamedNative(numero);
    }

    @MedirTiempo 
        public Optional<Cliente> buscarPorCorreoNamedNative(String correo){
        return this.clienteRepository.readByNumberNamedNative(correo);
    }
    @MedirTiempo 
     public Optional<Cliente> buscarPorNumeroCriteria(String numero){
        return this.clienteRepository.readByNumberCriteria(numero);
    }
@MedirTiempo 
     public  List<Cliente> buscarTodoCriteria(String numero, String telefono){
        return this.clienteRepository.readAllFiltros(numero, telefono);
    }



    @MedirTiempo 
     public  List<Cliente> buscarTodoNative(){
        return this.clienteRepository.readAllNative();
    }

    public void actualizar(Cliente cliente){
        this.clienteRepository.update(cliente);
    }

    public void eliminarPorId(Integer id){

        this.clienteRepository.delete(id);

    }


}