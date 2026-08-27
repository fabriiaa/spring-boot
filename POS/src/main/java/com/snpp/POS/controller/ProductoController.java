package com.snpp.POS.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.snpp.POS.entity.Producto;
import com.snpp.POS.service.ProductoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {
private final ProductoService productoService;


public ProductoController(ProductoService productoService) {
	super();
	this.productoService = productoService;
}
@GetMapping
public List<Producto> listar() {
return productoService.listar();
}
@GetMapping("/{id}")
public Producto obtener(@PathVariable Long id) {
return productoService.obtenerPorId(id);
}
@GetMapping("/stock-bajo/{minimo}")
public List<Producto> listarConStockBajo(@PathVariable Integer minimo) {
return productoService.listarConStockBajo(minimo);
}
@PostMapping
public Producto crear(@RequestBody Producto producto) {
return productoService.guardar(producto);
}
@PutMapping("/{id}")
public Producto actualizar(@PathVariable Long id, @RequestBody Producto producto) {
return productoService.actualizar(id, producto);
}
@DeleteMapping("/{id}")
public void eliminar(@PathVariable Long id) {
productoService.eliminar(id);
}
}