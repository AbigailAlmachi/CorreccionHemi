package ec.edu.uce.ka.vehiculo.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Table(name = "vehiculos")
@Entity
@NamedNativeQuery(name = "Vehiculo.buscarPrecioSuperior",query="SELECT * FROM vehiculos v WHERE v.vehi_precio > :precio", resultClass = Vehiculo.class)
public class Vehiculo {

    @Id
    @Column(name ="vehi_id")
    @SequenceGenerator(name ="seq_vehiculo",sequenceName ="seq_vehiculo",allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "seq_vehiculo")
    private Integer id;
    @Column(name ="vehi_placa")
    private String placa;
    @Column(name ="vehi_marca")
    private String modelo;
    @Column(name ="vehi_precio")
    private Double precio;
    @Column(name ="vehi_anio_fabricacion")
    private String anioFabricacion;
    @Column(name ="vehi_fecha_registro")
    private LocalDateTime fechaRegistro;
    


    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public Double getPrecio() {
        return precio;
    }
    public void setPrecio(Double precio) {
        this.precio = precio;
    }
    public String getAnioFabricacion() {
        return anioFabricacion;
    }
    public void setAnioFabricacion(String anioFabricacion) {
        this.anioFabricacion = anioFabricacion;
    }
    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }
    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }


    
}
