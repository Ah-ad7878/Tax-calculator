package pk.org.cas.taxcalculator;

import java.util.Scanner;

public class Tax {
    private int salary;

    //create scanner class
    Scanner sc = new Scanner(System.in);

    //create getter setter
    public void setSalary(int salary){
        this.salary = salary;
    }
    public int getSalary(){
        return salary;
    }

    //create constructor
    public Tax(){

    }
    public Tax(int salary){
        this.salary = salary;
    }

    public void input(){
        System.out.print("Enter your salary: ");
        setSalary(sc.nextInt());
    }
    public void output(){
        if (getSalary()<=100000){
            int tax = 2*getSalary()/100;
            System.out.println("Tax of "+getSalary()+" is "+tax);
        }else if(getSalary()<=500000){
            int tax2 = 5*getSalary()/100;
            System.out.println("Tax of "+getSalary()+" is "+tax2);
        } else if (getSalary()<=1000000) {
            int tax3 = 7*getSalary()/100;
            System.out.println("Tax of "+getSalary()+" is "+tax3);
        } else if (getSalary()<=2000000) {
            int tax4 = 10*getSalary()/100;
            System.out.println("Tax of "+getSalary()+" is "+tax4);
        }
        else {
            System.out.println("invalid Amount because company limit is less then 2100000rs ");
        }
    }
}
