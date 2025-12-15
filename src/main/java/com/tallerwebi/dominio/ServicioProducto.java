package com.tallerwebi.dominio;

import java.util.List;

public interface ServicioProducto {
    List<Producto> buscarProductosConStockMayorA(Integer stock);

    List<Producto> buscarProductosPorNombreParcial(String a);
}
