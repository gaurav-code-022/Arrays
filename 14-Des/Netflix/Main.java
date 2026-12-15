package Desember.array_14.Homework;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean running=true;
        while(running){
            System.out.println("Enter your choice : ");
            System.out.println("1 Add customer ");
            System.out.println("2 Search Customer ");
            System.out.println("3 Update Customer ");
            System.out.println("4 Delete Customer ");
            System.out.println("5 Show All Customer ");
            System.out.println("6 Exit ");
            System.out.print("Choice : ");
        int choice=sc.nextInt();
        switch (choice){
            case 1  :{
                Netflix.accUser();
                System.out.println();
                Netflix.sortDes();
                break;
            }
            case 2 :{
                System.out.print("Enter Name to search : ");
                String name=sc.next();
                Netflix.searchCustomer(name);
                System.out.println();
                break;
            }
            case 3 :{
                System.out.print("Which account you want to update (Enter userName):");
                String name = sc.next();
                Netflix.SetUpdate(name,sc);
                System.out.println();
                break;

            }
            case 4 :{
                System.out.print("Enter name to Delete user :");
                String name=sc.next();
                Netflix.deleteCustomer(name);
                System.out.println();
                break;
            }
            case 5 :{
                Netflix.display();
                System.out.println();
                break;
            }
            case 6 :{
                running=false;
                System.out.println();
                break;
            }

        }
        }
    }
}
