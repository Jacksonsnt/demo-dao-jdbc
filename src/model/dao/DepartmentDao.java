package model.dao;

import model.entities.Departament;

import java.util.List;

public interface DepartmentDao {

    void insert(Departament obj);
    void update(Departament obj);
    void deletedById(Integer id);
    Departament fincById(Integer id);
    List<Departament> findAll();
}
