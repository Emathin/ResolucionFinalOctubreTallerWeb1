package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.Producto;
import com.tallerwebi.dominio.ServicioProducto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ControladorProductoTest {
    @Mock
    private ServicioProducto servicioProducto;

    @InjectMocks
    private ControladorProducto controladorProducto;

    @Test
    public void testBuscarProductosConStockMayorA(){
        //Preparacion

        List<Producto> productosEsperados=new ArrayList<>();
        Producto P=new Producto("Mesa",10);
        Producto Q=new Producto("Silla",15);
        Producto R=new Producto("Lampara",5);

        productosEsperados.add(P);
        productosEsperados.add(Q);
        productosEsperados.add(R);

        when(servicioProducto.buscarProductosConStockMayorA(10)).thenReturn(productosEsperados);

        //Ejecucion

        ModelAndView mav=controladorProducto.buscarProductosConStockMayorA(10);

        //Contrastacion

        assertThat(mav.getViewName(),equalTo("lista-productos"));
        assertThat(mav.getModel().get("productos"),equalTo(productosEsperados));
        verify(servicioProducto).buscarProductosConStockMayorA(10);
    }

    @Test
    public void buscarProductosViaFormulario(){
        //Preparación
        String nombreBuscado="Mesa";

        Producto P=new Producto("Mesa",10);
        Producto Q=new Producto("Silla",15);
        Producto R=new Producto("Cama",20);

        List<Producto> lista= new ArrayList<Producto>();
        lista.add(P);
        lista.add(Q);
        lista.add(R);

        when(servicioProducto.buscarProductosPorNombreParcial(nombreBuscado)).thenReturn(lista);

        //Ejecución

        ModelAndView mav=controladorProducto.buscarProductosPorNombreParcial(nombreBuscado);

        //Contrastación
        assertThat(mav.getViewName(),equalTo("lista-productos"));
        assertThat(mav.getModel().get("productos"),equalTo(lista));
        verify(servicioProducto).buscarProductosPorNombreParcial(nombreBuscado);
    }
}
