package com.practica.tienda.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practica.tienda.models.Producto;



    public interface ProductoRepositorio extends JpaRepository <Producto, Long> {
    }


