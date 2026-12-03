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
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.repository.FacturaRepository;

@ApplicationScoped 
public class FacturaRepositoryImpl implements FacturaRepository{

    @Inject 
    private EntityManager entityManager;

    @Override
    public void create(Factura factura) {
        this.entityManager.persist(factura);

      }

    @Override
    public Optional <Factura> read(Integer id) {
        Factura factura = this.entityManager.find(Factura.class, id); 
        return Optional.ofNullable(factura);
        }

    @Override
    public void update(Factura factura) {
        this.entityManager.merge(factura);
        }

    @Override
    public void delete(Integer id) {
        Optional<Factura> factura = this.read(id);
        factura.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Factura> readByNumber(String numero) {
    
        TypedQuery <Factura> query = this.entityManager.createQuery("SELECT f FROM Factura f WHERE f.numero = :numeroVariable", Factura.class); 
        query.setParameter("numeroVariable", numero);
        return Optional.ofNullable(query.getSingleResult());
    }

    @Override
    public List<Factura> readAll() {
        TypedQuery<Factura> query = this.entityManager.createQuery("SELECT p FROM Pedido p", Factura.class );
        return query.getResultList();


         }

    @Override
    public Optional<Factura> readByNumberNative(String numero) {
  
        Query myQuery = this.entityManager.createNativeQuery("SELECT * FROM facturas f WHERE f.fac_numero= :numero", Factura.class);

        myQuery.setParameter("numero", numero);

        return Optional.ofNullable((Factura)myQuery.getSingleResult());

    }



    @Override
    public List<Factura> readAllNative() {

        Query myQuery = this.entityManager.createNativeQuery("SELECT * FROM facturas d", Factura.class);
        return myQuery.getResultList();

    }

    @Override
    public Optional<Factura> readByNumberNamed(String numero) {
    TypedQuery<Factura> myQuery = this.entityManager.createNamedQuery("Factura.buscarPorNumero", Factura.class);
        myQuery.setParameter("numero", numero);
         Factura factura = null;
      if(!myQuery.getResultList().isEmpty()){
       factura = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(factura);

}

    @Override
    public Optional<Factura> readByNumberNamedNative(String numero) {
      TypedQuery<Factura> myQuery = this.entityManager.createNamedQuery("Factura.buscarPorNumeroNative", Factura.class);
        myQuery.setParameter("numero", numero);
         Factura factura = null;
      if(!myQuery.getResultList().isEmpty()){
       factura = myQuery.getResultList().get(0);
      }
    return Optional.ofNullable(factura); }

    @Override
    public Optional<Factura> readByNumberCriteria(String numero) {
       // 1.Creamos la Clase que va a construir la consulta
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();

        // 2. Definir qué me va a responder la consulta
        CriteriaQuery<Factura> myQuery = myBuilder.createQuery(Factura.class);

        // 3. Definimos la tabla a la que vamos a consultar
        Root<Factura> entidad = myQuery.from(Factura.class);

        // 4. Definimos las condiciones de la consulta
        // Cada condición es un predicado, y se puede concatenar con and() o or()
        
        Predicate condicion = myBuilder.equal(entidad.get("numero"), numero);

        // 5. Definimos el SELECT de la consulta
        myQuery.select(entidad).where(condicion);

        TypedQuery< Factura> query = this.entityManager.createQuery(myQuery);
        Factura factura = null;
        if (!query.getResultList().isEmpty()) {
            factura = query.getResultList().get(0);
        }
        return Optional.ofNullable(factura);
    
    }



    @Override
    public List<Factura> readAllFiltros(String numero, Double precioMinimo) {
     // 1.Creamos la Clase que va a construir la consulta
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();

        // 2. Definir qué me va a responder la consulta
        CriteriaQuery<Factura> myQuery = myBuilder.createQuery(Factura.class);

        // 3. Definimos la tabla a la que vamos a consultar
        Root<Factura> entidad = myQuery.from(Factura.class);

        List<Predicate> condiciones = new ArrayList<>();

        if(numero != null){

        //numero = numero
        Predicate condicionNumero = myBuilder.equal(entidad.get("numero"), numero);
        condiciones.add(condicionNumero);
        }

          if(precioMinimo != 0){
            Predicate condicionPrecio  = myBuilder.equal(entidad.get("subtotal"), precioMinimo);
        condiciones.add(condicionPrecio);
        }

         // 5. Definimos el SELECT de la consulta
        myQuery.select(entidad).where(condiciones);

        TypedQuery<Factura> query = this.entityManager.createQuery(myQuery);
        
        return query.getResultList() ;
 }

}