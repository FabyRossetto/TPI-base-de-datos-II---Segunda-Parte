/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.foodstore.bd2.backend.productos;


import com.foodstore.bd2.backend.productos.ProductoRepository;
import com.foodstore.bd2.backend.productos.Producto;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    // CREATE: Guardar un nuevo producto
    public Producto crear(Producto producto) {
        producto.setActivo(true); // Se asegura de que entre activo
        return repository.save(producto);
    }

    // READ: Traer solo los que NO están dados de baja
    public List<Producto> listarActivos() {
        return repository.findByActivoTrue();
    }

    // UPDATE: Modificar campos específicos
    public Producto actualizar(String id, Producto datosNuevos) {
        return repository.findById(id).map(prod -> {
            prod.setNombre(datosNuevos.getNombre());
            prod.setDescripcion(datosNuevos.getDescripcion());
            prod.setPrecio(datosNuevos.getPrecio());
            prod.setCategoria(datosNuevos.getCategoria());
            prod.setStock(datosNuevos.getStock());
            return repository.save(prod);
        }).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    // DELETE: Baja lógica (Simulación de eliminación)
    public void bajaLogica(String id) {
        repository.findById(id).ifPresent(prod -> {
            prod.setActivo(false); // No se borra del disco, cambia de estado
            repository.save(prod);
        });
    }
}
