package Desember.array_14.Homework.position;

import java.util.Scanner;

public class Position {
    static void main(String[] args) {
        Position obj = new Position();
        obj.position();
    }

    Scanner sc = new Scanner(System.in);
    public void position(){
        System.out.print("Enter length of array -:");
        int length = sc.nextInt();
        int[] y = new int[length];

        System.out.println("Enter array element :");
        int position = 1;
        for (int i = 0; i < y.length; i++) {
            System.out.print("Position -"+position+++": ");
            y[i]=sc.nextInt();
        }

        System.out.println("Enter the position : ");
        int serchPosition = sc.nextInt();
        for (int i = serchPosition-1; i <y.length ; i++) {
            System.out.print(y[i]+" ");
        }
        for (int i = 0; i <serchPosition ; i++) {
            System.out.print(y[i]+" ");
        }

    }

}
