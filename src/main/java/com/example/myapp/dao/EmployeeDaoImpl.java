package com.example.myapp.dao;

import com.example.myapp.entities.Employee;
import com.example.myapp.entities.Role;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import jakarta.inject.Inject;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class EmployeeDaoImpl implements EmployeeDao {

    @Inject
    private SessionFactory sessionFactory;

    private Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public List<Employee> getAllEmployees() {
        String hql = "FROM Employee";
        Query<Employee> query = getSession().createQuery(hql, Employee.class);
        return query.getResultList();
    }

    @Override
    public Employee getEmployeeById(int id) {
        return getSession().get(Employee.class, id);
    }

    @Override
    public void saveEmployee(Employee employee) {
        getSession().merge(employee);
    }

    @Override
    public void deleteEmployee(int id) {
        Employee employee = getEmployeeById(id);
        if (employee != null) {
            getSession().remove(employee);
        }
    }

    /** ⭐ NEW METHOD for login lookup */
    @Override
    public Employee findByName(String username) {
        String hql = "FROM Employee e WHERE e.name = :username";
        Query<Employee> query = getSession().createQuery(hql, Employee.class);
        query.setParameter("username", username);

        return query.uniqueResultOptional().orElse(null);
    }

    @Override
    public Role getRoleByName(String name) {
        String hql = "FROM Role WHERE name = :name";
        return getSession()
                .createQuery(hql, Role.class)
                .setParameter("name", name)
                .uniqueResult();
    }

}
