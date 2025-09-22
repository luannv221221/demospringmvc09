package com.ra.model.dao.impl;

import com.ra.model.dao.ProductDAO;
import com.ra.model.entity.Product;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class ProductDAOImpl implements ProductDAO {
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<Product> findAll() {
        return entityManager.createQuery("from Product", Product.class).getResultList();
    }

    @Override
    public boolean save(Product product) {
        return false;
    }

    @Override
    public List<Product> getProductWithPagination(int page, int size,String keyword) {
        if (keyword.trim().isEmpty()) {
            keyword = null;
        }
        String hql ="FROM Product p WHERE (:keyword IS NULL OR p.productName LIKE concat('%',:keyword,'%'))";
        TypedQuery<Product> query = entityManager.createQuery(hql,Product.class);
        query.setParameter("keyword",keyword);
        query.setFirstResult((page - 1) * size);
        query.setMaxResults(size);
        return query.getResultList();
    }

    @Override
    public int count(String keyword) {
        if (keyword.trim().isEmpty()) {
            keyword = null;
        }
        String hql ="FROM Product p WHERE (:keyword IS NULL OR p.productName LIKE concat('%',:keyword,'%'))";
        TypedQuery<Product> query = entityManager.createQuery(hql,Product.class);
        query.setParameter("keyword",keyword);
        return query.getResultList().size();
    }
}
