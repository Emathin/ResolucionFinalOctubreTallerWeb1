package com.tallerwebi.infraestructura;

import com.tallerwebi.dominio.Producto;
import com.tallerwebi.dominio.RepositorioProducto;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.List;

@Repository("repositorioProducto")
public class RespositorioProductoImpl implements RepositorioProducto {

    private SessionFactory sessionFactory;

    @Autowired
    public RespositorioProductoImpl(SessionFactory sessionFactory){
        this.sessionFactory=sessionFactory;
    }

    @Override
    public List<Producto> buscarPorStockMayorA(Integer stock) {
        Session session= sessionFactory.getCurrentSession();

        CriteriaBuilder cb= session.getCriteriaBuilder();
        CriteriaQuery<Producto> cr=cb.createQuery(Producto.class);
        Root<Producto>  root=cr.from(Producto.class);

        cr.select(root).where(cb.greaterThan(root.get("stock"),stock));

        return session.createQuery(cr).getResultList();
    }

    @Override
    public void guardarProducto(Producto producto) {

        sessionFactory.getCurrentSession().save(producto);
    }

    @Override
    public List<Producto> buscarProductoPorNombreParcial(String nombre) {
        Session session=sessionFactory.getCurrentSession();

        CriteriaBuilder cb=session.getCriteriaBuilder();
        CriteriaQuery<Producto> cq=cb.createQuery(Producto.class);
        Root<Producto> root=cq.from(Producto.class);

        cq.select(root).where(cb.like(root.get("nombre"),"%"+nombre+"%"));

        return session.createQuery(cq).getResultList();
    }
}
