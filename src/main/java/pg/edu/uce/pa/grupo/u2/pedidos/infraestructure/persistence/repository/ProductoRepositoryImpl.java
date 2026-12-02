package pg.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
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
}