package com.practica.tienda.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import com.practica.tienda.models.Producto;
import com.practica.tienda.repositorio.ProductoRepositorio;

@Controller
public class ProductoController {

    private final ProductoRepositorio productoRepositorio;

    public ProductoController(ProductoRepositorio productoRepositorio) {
        this.productoRepositorio = productoRepositorio;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("productos", productoRepositorio.findAll());
        model.addAttribute("producto", new Producto()); // Añade esto
        return "index";
    }

    @PostMapping("/add")    
    public String addProducto(@ModelAttribute Producto producto) {
        productoRepositorio.save(producto);
        return "redirect:/";
    }
    
    @PostMapping("/delete/{id}")
    public String deleteProducto(@PathVariable Long id) {
        productoRepositorio.deleteById(id);
        return "redirect:/";
    }
}