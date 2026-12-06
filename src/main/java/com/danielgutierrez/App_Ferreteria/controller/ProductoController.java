package com.danielgutierrez.App_Ferreteria.controller;

import com.danielgutierrez.App_Ferreteria.model.Producto;
import com.danielgutierrez.App_Ferreteria.service.IProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/producto")
public class ProductoController {

    public final IProductoService producServ;

    public ProductoController(IProductoService producServ) {
        this.producServ = producServ;
    }

    //Endpoint de alta o guardar porducto
    @PostMapping("/guardar/")
    public ResponseEntity<?> guardarProducto(@RequestBody Producto producto){

        //Traer el producto desde la base de datos
        Producto productoCreado = producServ.saveProducto(producto);

        //Verificar que el producto no sea null
        if(productoCreado == null){
            return ResponseEntity.badRequest()
                    .body("Los datos del producto no son válidos");
        }

        //Retornar el producto en el caso que no sea null
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productoCreado);
    }

    //Endpoint de traer un producto
    @GetMapping("/traer/{idProducto}")
    public ResponseEntity<?> traerProducto(@PathVariable Long idProducto){

        Producto productoBd = producServ.findProducto(idProducto);

        if(productoBd == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se encuentra un producto con ese código");
        }
        return ResponseEntity.ok(productoBd);
    }

    //Endpoint de traer una lista de producto
    @GetMapping("/traer_lista/")
    public List<Producto> traerListaProductos(){
        List<Producto> listaDeProductos = producServ.findAllProducto();
    return listaDeProductos;
    }

    //Endpoint de Eliminar un producto
    @DeleteMapping("/eliminar/{idProducto}")
    public String eliminarProducto(@PathVariable Long idProducto){

        Producto productoBd = producServ.findProducto(idProducto);

        String mensaje = (productoBd == null) ? "El producto elimino correctamente" : "No existe el producto con dicho condigo";

        return mensaje;
    }

    //Endpoint de editar un producto
    @PutMapping()
    public Producto editarProducto(@PathVariable Long idProducto,
                                   @RequestBody Producto producto){

        //Traemos el Producto desde la base de datos con el Id ingresado
        Producto productoEdit = producServ.findProducto(idProducto);

        //Seteamos los valores
        productoEdit.setNombre(producto.getNombre());
        productoEdit.setMarca(producto.getMarca());
        productoEdit.setCategoria(producto.getCategoria());
        productoEdit.setPrecio(producto.getPrecio());
        productoEdit.setStock(producto.getStock());
        productoEdit.setDescripcion(producto.getDescripcion());

        //Mandamos el Producto modificado a la logica
        producServ.saveProducto(productoEdit);

        return producServ.findProducto(productoEdit.getIdProducto());
    }

}
