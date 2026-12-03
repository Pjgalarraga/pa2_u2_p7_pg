package pg.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;

public interface ClienteRepository {
        // Create
    public void create(Cliente cliente);

    // Read por id
     public Optional<Cliente> read(Integer id);

    public Optional<Cliente> readByNumber(String numero);
    
    public List<Cliente> readAll();

     public Optional<Cliente> readByNumberNative(String numero);

        public Optional<Cliente> readByNumberNamed(String numero);
    public Optional<Cliente> readByCorreoNamed(String correo);

         public Optional<Cliente> readByNumberNamedNative(String numero);
    public Optional<Cliente> readByCorreoNamedNative(String correo);

       public Optional<Cliente> readByNumberCriteria(String numero);
  
 public List<Cliente> readAllFiltros(String numero, String telefono);
    
    public List<Cliente> readAllNative();


    // Update
    public void update(Cliente pedido);

    // Delete
    public void delete(Integer id);

}