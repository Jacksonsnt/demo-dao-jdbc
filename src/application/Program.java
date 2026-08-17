package application;

import model.entities.Departament;
import model.entities.Seller;

import java.util.Date;

public class Program {
    public static void main(String[] args){

        Departament obj = new Departament(1,"Books");

        Seller seller= new Seller(21,"Jackes","jackes@gmail.com",new Date(),2000.00,obj);

        System.out.println(seller);

    }
}
