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
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Pago;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.repository.PagoRepository;

@ApplicationScoped 
public class PagoRepositoryImpl implements PagoRepository{

    @Inject 
    private EntityManager entityManage;

    @Override
    public void create(Pago pago) {
        this.entityManage.persist(pago);

       }

    @Override
    public Optional <Pago> read(Integer id) {
        Pago pago = this.entityManage.find(Pago.class, id); 
        return Optional.ofNullable(pago);
       }

    @Override
    public void update(Pago pago) {

        this.entityManage.merge(pago);

        }

    @Override
    public void delete(Integer id) {
       Optional<Pago> pago = this.read(id);
       pago.ifPresent(this.entityManage::remove);
       }

    @Override
    public Optional<Pago> readByNumber(String numero) {
      TypedQuery <Pago> query = this.entityManage.createQuery("SELECT p FROM Pago p WHERE p.numero = :numeroVariable", Pago.class);
      query.setParameter("numeroVariable", numero);

      return Optional.ofNullable(query.getSingleResult());
    
    }

  @Override
    public List<Pago> readAll() {
        TypedQuery<Pago> query = this.entityManage.createQuery("SELECT p FROM Pago p", Pago.class );
        return query.getResultList();


         }

    @Override
    public Optional<Pago> readByNumberNative(String numero) {
  
        Query myQuery = this.entityManage.createNativeQuery("SELECT * FROM pagos p WHERE p.pag_numero= :numero", Pago.class);

        myQuery.setParameter("numero", numero);

        return Optional.ofNullable((Pago)myQuery.getSingleResult());

    }



    @Override
    public List<Pago> readAllNative() {

        Query myQuery = this.entityManage.createNativeQuery("SELECT * FROM pagos p", Pago.class);
        return myQuery.getResultList();

    }

    @Override
    public Optional<Pago> readByNumberNamed(String numero) {
     TypedQuery<Pago> myQuery = this.entityManage.createNamedQuery("Pago.buscarPorNumero", Pago.class);
        myQuery.setParameter("numero", numero);
         Pago pago = null;
      if(!myQuery.getResultList().isEmpty()){
       pago = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(pago);

}

    @Override
    public Optional<Pago> readByNumberNamedNative(String numero) {
 TypedQuery<Pago> myQuery = this.entityManage.createNamedQuery("Pago.buscarPorNumeroNative", Pago.class);
        myQuery.setParameter("numero", numero);
         Pago pago = null;
      if(!myQuery.getResultList().isEmpty()){
       pago = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(pago);
 }

    @Override
    public Optional<Pago> readByNumberCriteria(String numero) {
      // 1.Creamos la Clase que va a construir la consulta
        CriteriaBuilder myBuilder = this.entityManage.getCriteriaBuilder();

        // 2. Definir qué me va a responder la consulta
        CriteriaQuery<Pago> myQuery = myBuilder.createQuery(Pago.class);

        // 3. Definimos la tabla a la que vamos a consultar
        Root<Pago> entidad = myQuery.from(Pago.class);

        // 4. Definimos las condiciones de la consulta
        // Cada condición es un predicado, y se puede concatenar con and() o or()
        
        Predicate condicion = myBuilder.equal(entidad.get("numero"), numero);

        // 5. Definimos el SELECT de la consulta
        myQuery.select(entidad).where(condicion);

        TypedQuery< Pago> query = this.entityManage.createQuery(myQuery);
        Pago pago = null;
        if (!query.getResultList().isEmpty()) {
            pago = query.getResultList().get(0);
        }
        return Optional.ofNullable(pago);
    
    }

    @Override
    public List<Pago> readAllFiltros(String numero, String estado, Double precioMinimo) {

          // 1.Creamos la Clase que va a construir la consulta
        CriteriaBuilder myBuilder = this.entityManage.getCriteriaBuilder();

        // 2. Definir qué me va a responder la consulta
        CriteriaQuery<Pago> myQuery = myBuilder.createQuery(Pago.class);

        // 3. Definimos la tabla a la que vamos a consultar
        Root<Pago> entidad = myQuery.from(Pago.class);

     List<Predicate> condiciones = new ArrayList<>();

        if(numero != null){

        //numero = numero
        Predicate condicionNumero = myBuilder.equal(entidad.get("numero"), numero);
        condiciones.add(condicionNumero);
        }

        if(estado != null){
            Predicate condicionidProducto = myBuilder.equal(entidad.get("estado"), estado);
        condiciones.add(condicionidProducto);
        }
          if(precioMinimo != 0){
            Predicate condicionPrecio  = myBuilder.equal(entidad.get("monto"), precioMinimo);
        condiciones.add(condicionPrecio);
        }

         // 5. Definimos el SELECT de la consulta
        myQuery.select(entidad).where(condiciones);

        TypedQuery<Pago> query = this.entityManage.createQuery(myQuery);
        
        return query.getResultList() ;}

}