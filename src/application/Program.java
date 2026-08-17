package application;

import model.dao.DaoFactory;
import model.dao.SellerDao;
import model.entities.Departament;
import model.entities.Seller;

import java.util.Date;

public class Program {
    public static void main(String[] args){

        Departament obj = new Departament(1,"Books");

        Seller seller= new Seller(21,"Jackes","jackes@gmail.com",new Date(),2000.00,obj);

        SellerDao sellerDao = DaoFactory.createSellerDao();

        System.out.println(seller);

    }
}
