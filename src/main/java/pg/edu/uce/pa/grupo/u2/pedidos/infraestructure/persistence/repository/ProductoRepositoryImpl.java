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
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.DetallePedido;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;

@ApplicationScoped 
public class ProductoRepositoryImpl implements ProductoRepository {

    @Inject 
    private  EntityManager entityManager;

    @Override
    public void create(Producto producto) {
        this.entityManager.persist(producto);
         }

    @Override
    public Optional <Producto> read(Integer id) {
        Producto producto = this.entityManager.find(Producto.class, id);
        return Optional.ofNullable(producto);
         }

    @Override
    public void update(Producto producto) {
        this.entityManager.merge(producto);
      }

    @Override
    public void delete(Integer id) {
         Optional<Producto> producto = this.read(id);

       producto.ifPresent(this.entityManager::remove);
        }

    @Override
    public Optional<Producto> readByNumber(String numero) {
      TypedQuery<Producto> query = this.entityManager.createQuery("SELECT p FROM Producto p WHERE p.numero = :numeroVariable", Producto.class);
      query.setParameter("numeroVariable", numero);
      return Optional.ofNullable(query.getSingleResult());
    }

  @Override
    public List<Producto> readAll() {
        TypedQuery<Producto> query = this.entityManager.createQuery("SELECT p FROM Producto p", Producto.class );
        return query.getResultList();


         }

    @Override
    public Optional<Producto> readByNumberNative(String numero) {
  
        Query myQuery = this.entityManager.createNativeQuery("SELECT * FROM productos p WHERE p.prod_numero= :numero", Producto.class);

        myQuery.setParameter("numero", numero);

        return Optional.ofNullable((Producto)myQuery.getSingleResult());

    }



    @Override
    public List<Producto> readAllNative() {

        Query myQuery = this.entityManager.createNativeQuery("SELECT * FROM productos p", Producto.class);
        return myQuery.getResultList();

    }

    @Override
    public Optional<Producto> readByNumberNamed(String numero) {
    TypedQuery<Producto> myQuery = this.entityManager.createNamedQuery("Producto.buscarPorNumero", Producto.class);
        myQuery.setParameter("numero", numero);
         Producto producto = null;
      if(!myQuery.getResultList().isEmpty()){
       producto = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(producto);

}

    @Override
    public Optional<Producto> readByNameNamed(String nombre) {
   TypedQuery<Producto> myQuery = this.entityManager.createNamedQuery("Producto.buscarPorNombre", Producto.class);
        myQuery.setParameter("nombre", nombre);
         Producto producto = null;
      if(!myQuery.getResultList().isEmpty()){
       producto = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(producto); 

}

    @Override
    public Optional<Producto> readByNameNamedNative(String nombre) {
   TypedQuery<Producto> myQuery = this.entityManager.createNamedQuery("Producto.buscarPorNombreNative", Producto.class);
        myQuery.setParameter("nombre", nombre);
         Producto producto = null;
      if(!myQuery.getResultList().isEmpty()){
       producto = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(producto); 
 }

    @Override
    public Optional<Producto> readByNumberNamedNative(String numero) {
     TypedQuery<Producto> myQuery = this.entityManager.createNamedQuery("Producto.buscarPorNumeroNative", Producto.class);
        myQuery.setParameter("numero", numero);
         Producto producto = null;
      if(!myQuery.getResultList().isEmpty()){
       producto = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(producto);
 }

    @Override
    public Optional<Producto> readByNumberCriteria(String numero) {
        // 1.Creamos la Clase que va a construir la consulta
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();

        // 2. Definir qué me va a responder la consulta
        CriteriaQuery<Producto> myQuery = myBuilder.createQuery(Producto.class);

        // 3. Definimos la tabla a la que vamos a consultar
        Root<Producto> entidad = myQuery.from(Producto.class);

        // 4. Definimos las condiciones de la consulta
        // Cada condición es un predicado, y se puede concatenar con and() o or()
        
        Predicate condicion = myBuilder.equal(entidad.get("numero"), numero);

        // 5. Definimos el SELECT de la consulta
        myQuery.select(entidad).where(condicion);

        TypedQuery< Producto> query = this.entityManager.createQuery(myQuery);
        Producto producto = null;
        if (!query.getResultList().isEmpty()) {
            producto = query.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
      
      }

    @Override
    public List<Producto> readAllFiltros(String numero, String producto, Double precioMinimo) {
      // 1.Creamos la Clase que va a construir la consulta
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();

        // 2. Definir qué me va a responder la consulta
        CriteriaQuery<Producto> myQuery = myBuilder.createQuery(Producto.class);

        // 3. Definimos la tabla a la que vamos a consultar
        Root<Producto> entidad = myQuery.from(Producto.class);

        
        List<Predicate> condiciones = new ArrayList<>();

        if(numero != null){

        //numero = numero
        Predicate condicionNumero = myBuilder.equal(entidad.get("numero"), numero);
        condiciones.add(condicionNumero);
        }

        if(producto != null){
        //producto like %producto%
        Predicate condicionProducto = myBuilder.like(entidad.get("nombre"), "%" + producto + "%");
        condiciones.add(condicionProducto);
        }

        if(precioMinimo != null){
        //precio >= precioMinimo
        Predicate condicionPrecio = myBuilder.greaterThanOrEqualTo(entidad.get("precio"), precioMinimo);
        condiciones.add(condicionPrecio);
        }
        // 5. Definimos el SELECT de la consulta
        myQuery.select(entidad).where(condiciones);

        TypedQuery<Producto> query = this.entityManager.createQuery(myQuery);
        
        return query.getResultList() ;

    }
}