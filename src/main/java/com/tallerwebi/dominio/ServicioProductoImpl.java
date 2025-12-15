package com.tallerwebi.dominio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
@Service
@Transactional
public class ServicioProductoImpl implements ServicioProducto{
    @Autowired
    private RepositorioProducto repositorioProducto;

    @Autowired
    public  ServicioProductoImpl(RepositorioProducto repositorioProducto){
        this.repositorioProducto = repositorioProducto;
    }

    @Override
    public List<Producto> buscarProductosConStockMayorA(Integer stock) {
        return repositorioProducto.buscarPorStockMayorA(stock);
    }

    @Override
    public List<Producto> buscarProductosPorNombreParcial(String a) {
        return repositorioProducto.buscarProductoPorNombreParcial(a);
    }
}
