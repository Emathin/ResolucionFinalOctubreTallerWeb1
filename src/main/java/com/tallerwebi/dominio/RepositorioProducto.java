package com.tallerwebi.dominio;

import java.util.List;

public interface RepositorioProducto {
    List<Producto> buscarPorStockMayorA(Integer stock);
    void guardarProducto(Producto producto);

    List<Producto> buscarProductoPorNombreParcial(String nombreParcial);
}
