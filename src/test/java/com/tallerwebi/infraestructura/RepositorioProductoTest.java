package com.tallerwebi.infraestructura;

import com.tallerwebi.config.SpringWebConfig;
import com.tallerwebi.dominio.Producto;
import com.tallerwebi.dominio.RepositorioProducto;
import com.tallerwebi.integracion.config.HibernateTestConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.web.WebAppConfiguration;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes={HibernateTestConfig.class, SpringWebConfig.class})
@WebAppConfiguration
@Transactional
public class RepositorioProductoTest {

    @Autowired
    private RepositorioProducto repositorioProducto;

    @Test
    public void buscarUnProductoConStockMayorAUnValor(){
        //Preparacion
        Producto P=new Producto("Mesa",10);
        Producto Q=new Producto("Silla",15);
        Producto R=new Producto("Cama",20);

        repositorioProducto.guardarProducto(P);
        repositorioProducto.guardarProducto(Q);
        repositorioProducto.guardarProducto(R);
        //Ejecucion
        List<Producto> resultados= repositorioProducto.buscarPorStockMayorA(16);

        //Contrastacion
        assertThat(resultados,hasSize(1));
        assertThat(resultados.get(0).getNombre(), equalTo("Cama"));
    }

    @Test
    @Transactional
    public void  buscarProductosPorNombreParcial(){
        //Preparación

        Producto P=new Producto("Mesa",10);
        Producto Q=new Producto("Silla",15);
        Producto R=new Producto("Cama",20);

        repositorioProducto.guardarProducto(P);
        repositorioProducto.guardarProducto(Q);
        repositorioProducto.guardarProducto(R);

        //Ejecución

        List<Producto> lista=repositorioProducto.buscarProductoPorNombreParcial("Me");

        //Contrastación

        assertThat(lista,hasSize(1));
        assertThat("Mesa",equalTo(lista.get(0).getNombre()));

    }
}
