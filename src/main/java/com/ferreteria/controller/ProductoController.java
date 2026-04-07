package com.ferreteria.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.ferreteria.model.Producto;
import com.ferreteria.repository.ProductoRepository;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(
    origins = "*",
    methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS},
    allowedHeaders = "*",
    maxAge = 3600
)
public class ProductoController {
    
    @Autowired
    private ProductoRepository productoRepository;
    
    // GET - Listar todos
    @GetMapping
    public List<Producto> listar() {
        return productoRepository.findAll();
    }
    
    // GET - Obtener producto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable String id) {
        return productoRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    // POST - Crear producto
    @PostMapping
    public Producto crear(@RequestBody Producto producto) {
        return productoRepository.save(producto);
    }
    
    // PUT - Actualizar producto
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable String id, @RequestBody Producto productoActualizado) {
        return productoRepository.findById(id)
            .map(producto -> {
                producto.setCodigo(productoActualizado.getCodigo());
                producto.setNombre(productoActualizado.getNombre());
                producto.setCantidad(productoActualizado.getCantidad());
                producto.setPrecioVenta(productoActualizado.getPrecioVenta());
                producto.setStockMinimo(productoActualizado.getStockMinimo());
                // fechaRegistro NO se actualiza, se conserva la original
                Producto guardado = productoRepository.save(producto);
                return ResponseEntity.ok(guardado);
            })
            .orElse(ResponseEntity.notFound().build());
    }
    
    // DELETE - Eliminar producto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        return productoRepository.findById(id)
            .map(producto -> {
                productoRepository.deleteById(id);
                return ResponseEntity.ok().<Void>build();
            })
            .orElse(ResponseEntity.notFound().build());
    }
}