package ec.edu.uce.ia.vehiculo.domain.repository;

import java.util.List;

import ec.edu.uce.ia.vehiculo.domain.model.Vehiculo;

public interface VehiculoRepository {

    public void consultar (Integer id);
    public void insertar (Vehiculo vehiculo);
    public void eliminar (Integer id);
    public void actualizar (Vehiculo vehiculo);
    public Vehiculo buscarPorPlaca(String placa);
    public List<Vehiculo> buscarPorPrecio(Double precio);
    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion,Double precioMaximo);

}
