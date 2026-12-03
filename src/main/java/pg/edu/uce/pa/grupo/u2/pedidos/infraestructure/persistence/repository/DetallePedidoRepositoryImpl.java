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
import pg.edu.uce.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.repository.DetallePedidoRepository;

@ApplicationScoped 
public class DetallePedidoRepositoryImpl implements DetallePedidoRepository{

    @Inject 
    private EntityManager entityManager;

    @Override
    public void create(DetallePedido detallePedido) {

        this.entityManager.persist(detallePedido);
      }

    @Override
    public Optional <DetallePedido> read(Integer id) {
        DetallePedido detallePedido = this.entityManager.find(DetallePedido.class, id);

        return Optional.ofNullable(detallePedido);
     }

    @Override
    public void update(DetallePedido detallePedido) {
        this.entityManager.merge(detallePedido);
        }

    @Override
    public void delete(Integer id) {
        Optional<DetallePedido> detallePedido = this.read(id);
        detallePedido.ifPresent(this.entityManager::remove);
        }

    @Override
    public Optional<DetallePedido> readByNumber(String numero) {
    
        TypedQuery <DetallePedido> query = this.entityManager.createQuery("SELECT d FROM DetallePedido d WHERE d.numero = :numeroVariable", DetallePedido.class);

        query.setParameter("numeroVariable", numero);

        return Optional.ofNullable(query.getSingleResult());
    }
    

  @Override
    public List<DetallePedido> readAll() {
        TypedQuery<DetallePedido> query = this.entityManager.createQuery("SELECT d FROM DetallePedido d", DetallePedido.class );
        return query.getResultList();


         }

    @Override
    public Optional<DetallePedido> readByNumberNative(String numero) {
  
        Query myQuery = this.entityManager.createNativeQuery("SELECT * FROM detallePedidos d WHERE d.dePe_numero= :numero", DetallePedido.class);

        myQuery.setParameter("numero", numero);

        return Optional.ofNullable((DetallePedido)myQuery.getSingleResult());

    }



    @Override
    public List<DetallePedido> readAllNative() {

        Query myQuery = this.entityManager.createNativeQuery("SELECT * FROM detallePedidos d", DetallePedido.class);
        return myQuery.getResultList();

    }

    @Override
    public Optional<DetallePedido> readByNumberNamed(String numero) {
    TypedQuery<DetallePedido> myQuery = this.entityManager.createNamedQuery("DetallePedido.buscarPorNumero", DetallePedido.class);
        myQuery.setParameter("numero", numero);
         DetallePedido detallePedido = null;
      if(!myQuery.getResultList().isEmpty()){
       detallePedido = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(detallePedido); 

}

    @Override
    public Optional<DetallePedido> readByProductIdNamed(int idProducto) {
    TypedQuery<DetallePedido> myQuery = this.entityManager.createNamedQuery("DetallePedido.buscarPorProducto", DetallePedido.class);
        myQuery.setParameter("idProducto", idProducto);
         DetallePedido detallePedido = null;
      if(!myQuery.getResultList().isEmpty()){
       detallePedido = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(detallePedido);

}

    @Override
    public Optional<DetallePedido> readByNumberNamedNative(String numero) {
   TypedQuery<DetallePedido> myQuery = this.entityManager.createNamedQuery("DetallePedido.buscarPorNumeroNative", DetallePedido.class);
        myQuery.setParameter("numero", numero);
         DetallePedido detallePedido = null;
      if(!myQuery.getResultList().isEmpty()){
       detallePedido = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(detallePedido); 
  }

    @Override
    public Optional<DetallePedido> readByProductIdNamedNative(int idProducto) {
    TypedQuery<DetallePedido> myQuery = this.entityManager.createNamedQuery("DetallePedido.buscarPorProductoNative", DetallePedido.class);
        myQuery.setParameter("idProducto", idProducto);
         DetallePedido detallePedido = null;
      if(!myQuery.getResultList().isEmpty()){
       detallePedido = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(detallePedido);  }

    @Override
    public Optional<DetallePedido> readByNumberCriteria(String numero) {
          // 1.Creamos la Clase que va a construir la consulta
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();

        // 2. Definir qué me va a responder la consulta
        CriteriaQuery<DetallePedido> myQuery = myBuilder.createQuery(DetallePedido.class);

        // 3. Definimos la tabla a la que vamos a consultar
        Root<DetallePedido> entidad = myQuery.from(DetallePedido.class);

        // 4. Definimos las condiciones de la consulta
        // Cada condición es un predicado, y se puede concatenar con and() o or()
        
        Predicate condicion = myBuilder.equal(entidad.get("numero"), numero);

        // 5. Definimos el SELECT de la consulta
        myQuery.select(entidad).where(condicion);

        TypedQuery< DetallePedido> query = this.entityManager.createQuery(myQuery);
        DetallePedido detallePedido = null;
        if (!query.getResultList().isEmpty()) {
            detallePedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(detallePedido);
    
    }

    @Override
    public List<DetallePedido> readAllFiltros(String numero, int idProducto, Double precioMinimo) {
      // 1.Creamos la Clase que va a construir la consulta
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();

        // 2. Definir qué me va a responder la consulta
        CriteriaQuery<DetallePedido> myQuery = myBuilder.createQuery(DetallePedido.class);

        // 3. Definimos la tabla a la que vamos a consultar
        Root<DetallePedido> entidad = myQuery.from(DetallePedido.class);

         List<Predicate> condiciones = new ArrayList<>();

        if(numero != null){

        //numero = numero
        Predicate condicionNumero = myBuilder.equal(entidad.get("numero"), numero);
        condiciones.add(condicionNumero);
        }

        if(idProducto != 0){
            Predicate condicionidProducto = myBuilder.equal(entidad.get("idProducto"), idProducto);
        condiciones.add(condicionidProducto);
        }
          if(precioMinimo != 0){
            Predicate condicionPrecio  = myBuilder.equal(entidad.get("subtotal"), precioMinimo);
        condiciones.add(condicionPrecio);
        }

         // 5. Definimos el SELECT de la consulta
        myQuery.select(entidad).where(condiciones);

        TypedQuery<DetallePedido> query = this.entityManager.createQuery(myQuery);
        
        return query.getResultList() ;


 }

        


}