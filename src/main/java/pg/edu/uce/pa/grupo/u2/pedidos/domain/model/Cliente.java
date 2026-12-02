package pg.edu.uce.pa.grupo.u2.pedidos.domain.model;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@NamedQueries({

        @NamedQuery(name = "Cliente.buscarPorNumero", query = "SELECT c FROM Cliente c Where c.numero = :numero"),
        @NamedQuery(name = "Cliente.buscarPorCorreo", query = "SELECT c FROM Cliente c Where c.correo = :correo")
})

@NamedNativeQueries ({

   @NamedNativeQuery (name = "Cliente.buscarPorNumeroNative", query = "SELECT * FROM clientes c WHERE c.clie_numero= :numero", resultClass = Cliente.class),
    @NamedNativeQuery (name = "Cliente.buscarPorCorreoNative", query = "SELECT * FROM clientes c WHERE c.clie_correo= :correo", resultClass = Cliente.class)
    
})

@Entity 
@Table(name = "clientes") 
public class Cliente {

    @Id 
    @SequenceGenerator(name = "cliente_seq", sequenceName = "clie_seq", allocationSize = 1) 
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cliente_seq")
    @Column(name = "clie_id")
    private int id;

    @Column(name = "clie_nombre")
    private String nombre; 

    @Column(name = "clie_correo")
    private String correo;

    @Column(name = "clie_telefono")
    private String telefono;

    @Column(name = "clie_direccion")
    private String direccion;

      @Column(name="clie_numero")
    private String numero;

    


    
    @Override
    public String toString() {
        return "Cliente [id=" + id + ", nombre=" + nombre + ", correo=" + correo + ", telefono=" + telefono
                + ", direccion=" + direccion + ", numero=" + numero + "]";
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }

    


}