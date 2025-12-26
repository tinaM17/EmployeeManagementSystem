package com.example.myapp.dao;


import com.example.myapp.entities.Role;
import jakarta.inject.Inject;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
public class RoleDaoImpl implements RoleDao {

    @Inject
    private SessionFactory sessionFactory;

    @Override
    public Role getByName(String name) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Role WHERE name = :name", Role.class)
                .setParameter("name", name)
                .uniqueResult();
    }
}
