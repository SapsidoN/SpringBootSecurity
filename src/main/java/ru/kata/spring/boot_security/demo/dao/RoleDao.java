package ru.kata.spring.boot_security.demo.dao;

import ru.kata.spring.boot_security.demo.entity.Role;

import java.util.List;

public interface RoleDao {

    public List<Role> findAll();

    List<Role> findByIds(List<Long> ids);
}
