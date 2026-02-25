package org.app.services;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.app.dto.ProductoDTO;
import org.app.models.Producto;
import org.app.utils.HibernateUtil;
import org.hibernate.Session;
import java.util.ArrayList;
import java.util.List;

public class Logica {
    private static Logica instance;

    public Logica(){}

    public static Logica getInstance(){
        if(instance == null){
            instance = new Logica();
        }
        return instance;
    }

    public ProductoDTO crearProducto(ProductoDTO productoDTO){
        try(Session session = HibernateUtil.getSession()){
            session.beginTransaction();

            Producto producto = new Producto();

            producto.setNombre(productoDTO.getNombre());
            producto.setStock(productoDTO.getStock());
            producto.setEsActivo(true);

            session.persist(producto);
            session.getTransaction().commit();

            productoDTO.setId(producto.getId());
            return productoDTO;
        }
    }

    public ProductoDTO obtenerProducto(int id){
        try(Session session = HibernateUtil.getSession()){
            Producto producto = session.get(Producto.class, id);
            if(producto == null || !producto.isEsActivo()){
                return null;
            }

            return new ProductoDTO(
                    producto.getId(),
                    producto.getNombre(),
                    producto.getStock(),
                    producto.isEsActivo()
            );
        }
    }

    public List<ProductoDTO> obtenerProductos(){
        try(Session session = HibernateUtil.getSession()){
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery cq = cb.createQuery(Producto.class);
            Root<Producto> root = cq.from(Producto.class);

            Predicate activoPredicate = cb.equal(root.get("esActivo"), true);
            cq.where(activoPredicate);

            List<Producto> productos = session.createQuery(cq).list();
            List<ProductoDTO> productosDTO = new ArrayList<>();

            for(Producto producto : productos){
                productosDTO.add(new ProductoDTO(
                        producto.getId(),
                        producto.getNombre(),
                        producto.getStock(),
                        producto.isEsActivo()
                ));
            }
            return productosDTO;
        }
    }

    public ProductoDTO actualizarProducto(ProductoDTO productoDTO, int id){
        try(Session session = HibernateUtil.getSession()){
            session.beginTransaction();
            Producto producto = session.get(Producto.class, id);

            if(producto == null || !producto.isEsActivo()){
                throw new RuntimeException("Producto no encontrado");
            }

            producto.setNombre(productoDTO.getNombre());
            producto.setStock(productoDTO.getStock());
            producto.setEsActivo(producto.isEsActivo());

            session.merge(producto);
            session.getTransaction().commit();

            return productoDTO;
        }
    }

    public void eliminarProducto(int id){
        try(Session session = HibernateUtil.getSession()){
            session.beginTransaction();

            Producto producto = session.get(Producto.class, id);
            if(producto == null || !producto.isEsActivo()){
                throw new RuntimeException("Producto no encontrado");
            }

            producto.setEsActivo(false);

            session.merge(producto);
            session.getTransaction().commit();
        }
    }

}
