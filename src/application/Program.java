package application;

import model.dao.DaoFactory;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

import java.nio.channels.SelectableChannel;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        SellerDao sellerDao = DaoFactory.createSellerDao();
        System.out.println("=== TEST 1: seller findByID ====");
        Seller seller = sellerDao.findById(3);
        System.out.println(seller);

        System.out.println("=== TEST 2: seller findByDepartment ====");
        Department department = new Department(2,null);
        List<Seller> list = sellerDao.findByDepartment(department);
        for (Seller obj: list){
            System.out.println(obj);
        }

        System.out.println("=== TEST 3: seller findByAll ====");
        list = sellerDao.findAll();
        for (Seller obj: list){
            System.out.println(obj);
        }

        System.out.println("=== TEST 4: seller Insert ====");
        Seller newSeller = new Seller(0,"Greg","greg@gmail.com",new Date(),2000.00,department);
        sellerDao.insert(newSeller);
        System.out.println("inserted! new id = "+newSeller.getId());

        System.out.println("=== TEST 5: seller Update ====");
        seller = sellerDao.findById(1);
        seller.setName("Marth Waine");
        sellerDao.update(seller);
        System.out.println("update completed");

        System.out.println("=== TEST 5: seller Delet ====");
        System.out.println("Digite um id:");
        int id = sc.nextInt();
        sellerDao.deletedById(id);
        System.out.println("Delete completed");
        sc.close();
    }
}
