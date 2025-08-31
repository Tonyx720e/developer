package com.practica.tienda.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practica.tienda.models.Producto;
import com.practica.tienda.repositorio.ProductoRepositorio;

@RestController
@RequestMapping("/api/productos")
public class ProductoRescontroller {
    private final ProductoRepositorio productoRepositorio;

    public ProductoRescontroller(ProductoRepositorio productoRepositorio) {
        this.productoRepositorio = productoRepositorio;
    }

    @GetMapping
    public List<Producto> getTodosLosProductos() {
        return productoRepositorio.findAll();
    }

    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto) {
        return productoRepositorio.save(producto);
    }

    @PutMapping("/{id}")

    public Producto actualizarProducto(@PathVariable Long id, @RequestBody Producto actualizarProducto) {
        Producto producto = productoRepositorio.findById(id).orElseThrow();
        producto.setNombre(actualizarProducto.getNombre());
        producto.setPrecio(actualizarProducto.getPrecio());
        producto.setStock(actualizarProducto.getStock());
        return productoRepositorio.save(producto);

    }

    @DeleteMapping("/{id}")
    public void deleteProducto(@PathVariable Long idLong) {
        productoRepositorio.deleteById(idLong);
    }
}
