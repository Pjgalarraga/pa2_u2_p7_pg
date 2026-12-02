package pg.edu.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.NamedQueries;

@NamedQueries({

        @NamedQuery(name = "DetallePedido.buscarPorNumero", query = "SELECT d FROM DetallePedido d Where d.numero = :numero"),
        @NamedQuery(name = "DetallePedido.buscarPorProducto", query = "SELECT d FROM DetallePedido d Where d.idProducto = :idProducto")
})

@NamedNativeQueries ({

   @NamedNativeQuery (name = "DetallePedido.buscarPorNumeroNative", query = "SELECT * FROM detallePedidos d WHERE d.dePe_numero= :numero", resultClass = DetallePedido.class),
    @NamedNativeQuery (name = "DetallePedido.buscarPorProductoNative", query = "SELECT * FROM detallePedidos d WHERE d.dePe_idProducto= :idProducto", resultClass = DetallePedido.class)
    
})



@Entity 
@Table(name = "detallePedidos") 
public class DetallePedido {

    @Id 
    @SequenceGenerator(name = "detallePedido_seq", sequenceName = "dePe_seq", allocationSize = 1) 
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "detallePedido_seq")
    @Column(name = "dePe_id")
    private int id;

     @Column(name = "dePe_cantidad")
    private int cantidad;

     @Column(name = "dePe_precioUnitario")
    private double precioUnitario;

     @Column(name = "dePe_subtotal")
    private double subtotal;

     @Column(name = "dePe_idProducto")
    private int idProducto;

      @Column(name="dePe_numero")
    private String numero;

    

    
    @Override
    public String toString() {
        return "DetallePedido [id=" + id + ", cantidad=" + cantidad + ", precioUnitario=" + precioUnitario
                + ", subtotal=" + subtotal + ", idProducto=" + idProducto + ", numero=" + numero + "]";
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public double getPrecioUnitario() {
        return precioUnitario;
    }
    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
    public double getSubtotal() {
        return subtotal;
    }
    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
    public int getIdProducto() {
        return idProducto;
    }
    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }
    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }

    

}