package com.danielgutierrez.App_Ferreteria.service;

import com.danielgutierrez.App_Ferreteria.model.Producto;
import com.danielgutierrez.App_Ferreteria.repository.IProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService implements IProductoService{

    public IProductoRepository productoRepo;

    public ProductoService(IProductoRepository productoRepo) {
        this.productoRepo = productoRepo;
    }

    @Override
    public Producto saveProducto(Producto producto) {

        //Validación de que el producto no sea null
        if (producto == null) {
            return null;
        }
        //Id se genera automaticamnete en la BD y con esto la devolvemos junto con el producto
        return productoRepo.save(producto);

    }

    @Override
    public Producto findProducto(Long idProducto) {
        Producto productoBd = productoRepo.findById(idProducto).orElse(null);
        return productoBd;
    }

    @Override
    public List<Producto> findAllProducto() {
        List<Producto> listaProducto = productoRepo.findAll();
        return listaProducto;
    }

    @Override
    public Producto editProducto(Long idProducto, Producto producto) {

        //Buscar si existe el producto
        Producto prodExistente = this.findProducto(idProducto);

        //Validar
        if (prodExistente == null){
            return null;
        }


        //Actualizamos lod datos con el producto
        prodExistente.setCategoria(producto.getCategoria());
        prodExistente.setDescripcion(producto.getDescripcion());
        prodExistente.setMarca(producto.getMarca());
        prodExistente.setStock(producto.getStock());
        prodExistente.setPrecio(producto.getPrecio());
        prodExistente.setNombre(producto.getNombre());

        return this.saveProducto(prodExistente);
    }

    @Override
    public boolean deleteProducto(Long idProducto) {

        //Buscar y traer el producto
        Producto prodExistente = this.findProducto(idProducto);

        //Validacion
        if (prodExistente == null){
            return false;
        }

        //Si el producto llega a existir se elimina
        productoRepo.deleteById(idProducto);
        return true;
    }

    //Validar si cada uno de los elementos es null o no.
    

}
