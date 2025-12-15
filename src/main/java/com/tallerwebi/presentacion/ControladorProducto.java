package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.Producto;
import com.tallerwebi.dominio.ServicioProducto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/productos")
public class ControladorProducto {

    private ServicioProducto servicioProducto;

    @Autowired
    public void ControladorProducto(ServicioProducto servicioProducto){
        this.servicioProducto = servicioProducto;
    }

    @GetMapping("/stock/mayor-a/{valor}")
    public ModelAndView buscarProductosConStockMayorA(@PathVariable("valor")Integer stock){
        List<Producto> lista= servicioProducto.buscarProductosConStockMayorA(stock);

        ModelMap modelo=new ModelMap();
        modelo.put("productos",lista);

        return new ModelAndView("lista-productos",modelo);

    }
    @PostMapping("/buscar")
    public ModelAndView buscarProductosPorNombreParcial(@RequestParam("nombre")String nombreBuscado) {

        List<Producto> lista=servicioProducto.buscarProductosPorNombreParcial(nombreBuscado);

        ModelMap modelo=new ModelMap();
        modelo.put("productos",lista);

        return new ModelAndView("lista-productos",modelo);
    }

    // Ruta: GET /productos/inicio
    @GetMapping("/inicio")
    public ModelAndView irAInicio() {
        ModelMap modelo = new ModelMap();

        // Enviamos una lista vacía para que Thymeleaf no se queje al intentar leer "productos"
        modelo.put("productos", new ArrayList<Producto>());

        return new ModelAndView("lista-productos", modelo);
    }
}
