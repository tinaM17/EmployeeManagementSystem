package com.example.myapp.dao;

import com.example.myapp.entities.Role;

public interface RoleDao {
    Role getByName(String name);

}
