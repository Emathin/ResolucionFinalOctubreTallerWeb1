package com.tallerwebi.dominio;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.*;


@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
public class ServicioProductoTest {

    @Mock
    private RepositorioProducto repositorioProducto;

    @InjectMocks
    private ServicioProductoImpl servicioProducto;

    @Test
    public void buscarUnProductoConStockMayorAUnValor(){
        //Preparacion

        Producto P=new Producto("Mesa",10);
        Producto Q=new Producto("Silla",15);
        Producto R=new Producto("Cama",20);

        List<Producto> productos= new ArrayList<Producto>();
        productos.add(P);
        productos.add(Q);
        productos.add(R);

        when(repositorioProducto.buscarPorStockMayorA(10)).thenReturn(productos);

        //Ejecucion

        List<Producto> resultados= servicioProducto.buscarProductosConStockMayorA(10);

        //Contrastacion

        assertThat(productos,equalTo(resultados));
        assertThat(resultados, hasSize(3));
        verify(repositorioProducto,times(1)).buscarPorStockMayorA(10);
    }

    @Test
    public void buscarProductosPorNombreParcial(){
        //Preparación
        Producto P=new Producto("Mesa",10);
        Producto Q=new Producto("Silla",15);
        Producto R=new Producto("Cama",20);

        List<Producto> lista= new ArrayList<Producto>();
        lista.add(P);
        lista.add(Q);
        lista.add(R);

        when(repositorioProducto.buscarProductoPorNombreParcial("a")).thenReturn(lista);

        //Ejecución

        List<Producto> listaObtenida=servicioProducto.buscarProductosPorNombreParcial("a");

        //Validación
        assertThat(listaObtenida,hasSize(3));
        assertThat(lista,equalTo(listaObtenida));
        verify(repositorioProducto,times(1)).buscarProductoPorNombreParcial("a");

    }
}
