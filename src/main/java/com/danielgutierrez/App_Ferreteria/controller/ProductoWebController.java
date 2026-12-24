package com.danielgutierrez.App_Ferreteria.controller;

import com.danielgutierrez.App_Ferreteria.model.Producto;
import com.danielgutierrez.App_Ferreteria.service.IProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping
public class ProductoWebController {

    private final IProductoService produServi;

    public ProductoWebController(IProductoService produServi) {
        this.produServi = produServi;
    }

    //Traer la lista de productos
    @GetMapping
    public String traerProductos (Model model){
        model.addAttribute(
                "productos",
                produServi.findAllProducto()
        );

        return "productos/lista";
    }

    //Traer la pagina/vista del formulario
    @GetMapping("/nuevo")
    public String mostrarFormulario (Model model) {

        model.addAttribute("producto", new Producto());
        model.addAttribute("titulo", "Registrar Producto");

        return "producto/formulario";
    }


    //Guardar el formulario
    @PostMapping("/crear")
    public String crearProducto (@ModelAttribute Producto producto, Model model){

        Producto resultado;

        if(producto.getIdProducto() == null) {
            resultado = produServi.saveProducto(producto);
        } else {
            resultado = produServi.editProducto(
                    producto.getIdProducto(),
                    producto
            );
        }

        if (resultado == null) {
            model.addAttribute("producto", producto);
            model.addAttribute(
                    "titulo",
                    producto.getIdProducto() == null
                    ? "Registrar producto"
                    : "Editar Producto"
            );
            model.addAttribute(
                    "error",
                    "Revisá los datos. Nombre, marca y categoría son obligatorios. " +
                            "El precio debe ser mayor a cero y el stock no puede ser negativo."
            );
            return "productos/formulario";
        }
        return "redirect:/productos";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long idProducto){

        produServi.deleteProducto(idProducto);

        return "redirect:/productos";
    }

}
