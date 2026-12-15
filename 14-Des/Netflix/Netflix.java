package Desember.array_14.Homework;

import java.util.Scanner;

public class Netflix {
    private String name;
    private String email;
    private String password;
    private double subPrice;
    private String prefLanguage;
    private Scanner sc = new Scanner(System.in);
    private static Netflix[] netflix = new Netflix[2];

    public static void accUser(){
        for (int i = 0; i < netflix.length; i++) {
            netflix[i]=new Netflix();
            netflix[i].acceptInfo();
        }
    }

    public static void sortDes(){
        for (int i = 0; i < netflix.length; i++) {
            for (int j = i+1; j < netflix.length; j++) {
              if (netflix[i].subPrice<netflix[j].subPrice){
                  Netflix temp = netflix[i];
                  netflix[i]=netflix[j];
                  netflix[j]=temp;
              }
            }
        }
    }
    public static void display(){
        for (int i = 0; i < netflix.length ; i++) {
            if (netflix[i] != null) {
                netflix[i].showInfo();
                System.out.println();
            }
        }
    }
    public static void searchCustomer(String name){
        for (int i = 0; i < netflix.length; i++) {
            if (netflix[i].name.equals(name)){
                netflix[i].showInfo();
                return;
            }
        }
        System.err.println("Sorry! user not found .");
    }
    public static void deleteCustomer(String name){
        int index = update(name);
        if (index == -1){
            System.err.println("User not Found !");
            return;
        }
        netflix[index]=null;
        System.out.println("User Removed .");
    }


    static int update(String name){
        for (int i = 0; i < netflix.length; i++) {
            if (netflix[i].name.equals(name)){
                return i;
            }
        }

        return -1;
    }

    public static void SetUpdate(String name, Scanner sc){
        int index = update(name);
        if (index == -1){
            System.err.println("User not found !");
            return;
        }
        boolean update = true;
        while (update) {
            System.out.println("*** Profile Update ***");
            System.out.println("What you want to update :");
            System.out.println("1 Update Name ");
            System.out.println("2 Email ");
            System.out.println("3 Password ");
            System.out.println("4 Preferred Language ");
            System.out.println("5 Show Profile / Exit :");
            System.out.println("6 Exit ");
            int mod = sc.nextInt();
            switch (mod) {
                case 1: {
                    System.out.print("Enter new name : ");
                    String newName = sc.next();
                    netflix[index].name = newName;
                    break;
                }
                case 2: {
                    System.out.print("Enter new Email : ");
                    String newEmail = sc.next();
                    netflix[index].email = newEmail;
                    break;
                }
                case 3: {
                    System.out.print("Enter new Password : ");
                    String newPass = sc.next();
                    netflix[index].setPassword(newPass);
                    break;
                }
                case 4: {
                    System.out.print("Enter new Prefered Lang : ");
                    String newPrefLang = sc.next();
                    netflix[index].setPrefLanguage(newPrefLang);
                    break;
                }
                case 5: {
                    netflix[index].showInfo();
                    update = false;
                }
            }

            }
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public double getSubPrice() {
        return subPrice;
    }
    public void setSubPrice(double subPrice) {
        this.subPrice = subPrice;
    }
    public String getPrefLanguage() {
        return prefLanguage;
    }
    public void setPrefLanguage(String prefLanguage) {
        this.prefLanguage = prefLanguage;
    }

    public  void acceptInfo(){
        System.out.println("Enter Your Info. : ");
        System.out.print("Enter UserName : ");
        setName(sc.next());
        System.out.print("Enter Email ID : ");
        setEmail(sc.next());
        System.out.print("Enter Your Password : ");
        setPassword(sc.next());
        System.out.print("Enter Subscription Price : ");
        setSubPrice(sc.nextDouble());
        System.out.print("Enter Prefered Language : ");
        setPrefLanguage(sc.next());
    }
    public void showInfo(){
        System.out.println("Your Profile -: ");
        System.out.println("Name : "+getName());
        System.out.println("Registered Email -: "+getEmail());
        System.out.println("Password -: "+getPassword());
        System.out.println("Subscription Price -: "+getSubPrice());
        System.out.println("Prefered Language -: "+getPrefLanguage());
    }

}
