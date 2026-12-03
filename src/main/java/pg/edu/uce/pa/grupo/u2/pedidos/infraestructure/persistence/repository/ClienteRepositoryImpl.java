package pg.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;

@ApplicationScoped 
public class ClienteRepositoryImpl implements  ClienteRepository{


    @Inject 
  private  EntityManager entityManager;


    @Override
    public void create(Cliente cliente) {
   this.entityManager.persist(cliente);
    }

    @Override
    public Optional <Cliente> read(Integer id) {
        Cliente pedido = this.entityManager.find(Cliente.class, id);

        return Optional.ofNullable(pedido);
   
    }

    @Override
    public void update(Cliente pedido) {

        this.entityManager.merge(pedido);
     
    }

    @Override
    public void delete(Integer id) {

   Optional<Cliente> cliente = this.read(id);
   cliente.ifPresent(this.entityManager::remove);
       
    }

    @Override
    public Optional<Cliente> readByNumber(String numero) {
           
        TypedQuery<Cliente> query = this.entityManager.createQuery("SELECT c FROM Cliente c WHERE c.numero = :numeroVariable", Cliente.class);

        query.setParameter("numeroVariable", numero);
        
        return Optional.ofNullable(query.getSingleResult());


       }

     @Override
    public List<Cliente> readAll() {
        TypedQuery<Cliente> query = this.entityManager.createQuery("SELECT c FROM Cliente c", Cliente.class );
        return query.getResultList();


         }

    @Override
    public Optional<Cliente> readByNumberNative(String numero) {
  
        Query myQuery = this.entityManager.createNativeQuery("SELECT * FROM clientes c WHERE c.clie_numero= :numero", Cliente.class);

        myQuery.setParameter("numero", numero);

        return Optional.ofNullable((Cliente)myQuery.getSingleResult());

    }



    @Override
    public List<Cliente> readAllNative() {

        Query myQuery = this.entityManager.createNativeQuery("SELECT * FROM clientes c", Cliente.class);
        return myQuery.getResultList();

    }

    @Override
    public Optional<Cliente> readByNumberNamed(String numero) {
      TypedQuery<Cliente> myQuery = this.entityManager.createNamedQuery("Cliente.buscarPorNumero", Cliente.class);
        myQuery.setParameter("numero", numero);
         Cliente cliente = null;
      if(!myQuery.getResultList().isEmpty()){
       cliente = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(cliente); 

}

    @Override
    public Optional<Cliente> readByCorreoNamed(String correo) {
         TypedQuery<Cliente> myQuery = this.entityManager.createNamedQuery("Cliente.buscarPorCorreo", Cliente.class);
        myQuery.setParameter("correo", correo);
         Cliente cliente = null;
      if(!myQuery.getResultList().isEmpty()){
       cliente = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(cliente); 

}

    @Override
    public Optional<Cliente> readByNumberNamedNative(String numero) {
      TypedQuery<Cliente> myQuery = this.entityManager.createNamedQuery("Cliente.buscarPorNumeroNative", Cliente.class);
        myQuery.setParameter("numero", numero);
         Cliente cliente = null;
      if(!myQuery.getResultList().isEmpty()){
       cliente = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(cliente);  }

    @Override
    public Optional<Cliente> readByCorreoNamedNative(String correo) {
    TypedQuery<Cliente> myQuery = this.entityManager.createNamedQuery("Cliente.buscarPorCorreoNative", Cliente.class);
        myQuery.setParameter("correo", correo);
         Cliente cliente = null;
      if(!myQuery.getResultList().isEmpty()){
       cliente = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(cliente);  }

    @Override
    public Optional<Cliente> readByNumberCriteria(String numero) {
         // 1.Creamos la Clase que va a construir la consulta
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();

        // 2. Definir qué me va a responder la consulta
        CriteriaQuery<Cliente> myQuery = myBuilder.createQuery(Cliente.class);

        // 3. Definimos la tabla a la que vamos a consultar
        Root<Cliente> entidad = myQuery.from(Cliente.class);

        // 4. Definimos las condiciones de la consulta
        // Cada condición es un predicado, y se puede concatenar con and() o or()
        
        Predicate condicion = myBuilder.equal(entidad.get("numero"), numero);

        // 5. Definimos el SELECT de la consulta
        myQuery.select(entidad).where(condicion);

        TypedQuery< Cliente> query = this.entityManager.createQuery(myQuery);
        Cliente cliente = null;
        if (!query.getResultList().isEmpty()) {
            cliente = query.getResultList().get(0);
        }
        return Optional.ofNullable(cliente); }

    @Override
    public List<Cliente> readAllFiltros(String numero, String telefono) {
         // 1.Creamos la Clase que va a construir la consulta
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();

        // 2. Definir qué me va a responder la consulta
        CriteriaQuery<Cliente> myQuery = myBuilder.createQuery(Cliente.class);

        // 3. Definimos la tabla a la que vamos a consultar
        Root<Cliente> entidad = myQuery.from(Cliente.class);
      List<Predicate> condiciones = new ArrayList<>();

        if(numero != null){

        //numero = numero
        Predicate condicionNumero = myBuilder.equal(entidad.get("numero"), numero);
        condiciones.add(condicionNumero);
        }

        if(telefono != null){
            Predicate condicionTelefono  = myBuilder.equal(entidad.get("telefono"), telefono);
        condiciones.add(condicionTelefono);
        }

         // 5. Definimos el SELECT de la consulta
        myQuery.select(entidad).where(condiciones);

        TypedQuery<Cliente> query = this.entityManager.createQuery(myQuery);
        
        return query.getResultList() ;
    
    }
    
    

}