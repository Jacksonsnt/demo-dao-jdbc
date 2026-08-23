package application;

import model.dao.DaoFactory;
import model.dao.DepartmentDao;
import model.entities.Department;

import java.util.List;
import java.util.Scanner;

public class Program2 {
    public void main(String[] args){
        Scanner sc = new Scanner(System.in);

        DepartmentDao departmentDao = DaoFactory.createDepartmentDao();

        System.out.println("=== TEST 1: findById =======");
        Department department = departmentDao.findById(3);
        System.out.println(department);

        System.out.println("\n=== TEST 2: findAll =======");
        List<Department> list = departmentDao.findAll();
        for (Department dep :list){
            System.out.println(dep);
        }

        System.out.println("\n=== TEST 3: insert =======");
        Department newDepartment = new Department(0,"Musics");
        departmentDao.insert(newDepartment);
        System.out.println("new departmen inseted: "+ newDepartment.getId());

        System.out.println("\n=== TEST 4: update =======");
        Department dep2 = departmentDao.findById(5);
        dep2.setName("RAP");
        departmentDao.update(dep2);
        System.out.println("update completed");

        System.out.println("\n=== TEST 5: delete =======");
        System.out.println("Enter id for delete test:");
        int id = sc.nextInt();
        departmentDao.deletedById(id);
        System.out.println("delete completed");
    }
}
