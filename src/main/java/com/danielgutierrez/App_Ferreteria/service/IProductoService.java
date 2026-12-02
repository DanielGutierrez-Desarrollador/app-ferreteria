package com.danielgutierrez.App_Ferreteria.service;

import com.danielgutierrez.App_Ferreteria.model.Producto;

import java.util.List;

public interface IProductoService {

    //Alta o Guardar Producto
    public Producto saveProducto(Producto producto);

    //Traer Producto
    public Producto findProducto(Long idProducto);

    //Traer una lista de producto
    public List<Producto> findAllProducto();

    //Editar Producto
    public Producto editProducto(Long idProducto, Producto producto);

    //Eliminar Producto
    public boolean deleteProducto(Long idProducto);
}
