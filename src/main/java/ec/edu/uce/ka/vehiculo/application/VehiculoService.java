package ec.edu.uce.ka.vehiculo.application;

import java.util.List;

import ec.edu.uce.ka.vehiculo.domain.model.Vehiculo;
import ec.edu.uce.ka.vehiculo.domain.repository.VehiculoRepository;
import ec.edu.uce.ka.vehiculo.infraestructure.interceptor.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {
    @Inject
    private VehiculoRepository vehiculoRepository;

    @Auditar
    public void consultar (Integer id){
        this.vehiculoRepository.consultar(id);
    }
     @Auditar
    public void insertar (Vehiculo vehiculo){
    this.vehiculoRepository.insertar(vehiculo);
    }
     @Auditar
    public void eliminar (Integer id){
    this.vehiculoRepository.eliminar(id);
    }
     @Auditar
    public void actualizar (Vehiculo vehiculo){
    this.vehiculoRepository.actualizar(vehiculo);
    }
    public Vehiculo buscarPorPlaca(String placa){
    return  this.vehiculoRepository.buscarPorPlaca(placa);
    }
    public List<Vehiculo> buscarPorPrecio(Double precio){
   return  this.vehiculoRepository.buscarPorPrecio(precio);
    }
    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion,Double precioMaximo){
     return  this.vehiculoRepository.buscarPorFiltros(marca, modelo, anioFabricacion, precioMaximo);
    }

}
