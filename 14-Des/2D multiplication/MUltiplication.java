package Desember.array_14.Homework.position;

import java.util.Scanner;

public class MUltiplication {
    Scanner sc = new Scanner(System.in);
    static void main(String[] args) {
        MUltiplication obj = new MUltiplication();

        System.out.println("Entere array elements :");
        int[][] y = new int[3][3];
        int[][] z  = new int[3][3];
        int[][] temp = new int[3][3];

        obj.acc(y);
        obj.acc(z);
        obj.show(y);
        obj.show(z);
        obj.mul(y,z,temp);
        obj.show(temp);
//        System.out.println(Arrays.toString(temp));

}
        public void acc(int[][] y){
            System.out.println("Enter array values -:");
            for (int i = 0; i <y.length ; i++) {
                for (int j = 0; j < y[i].length; j++) {
                    y[i][j]= sc.nextInt();
                }

            }
        }

        public void show(int[][] y ){
            System.out.println("Array is -: ");
            for (int i = 0; i <y.length ; i++) {
                for (int j = 0; j <y[i].length ; j++) {
                    System.out.print(y[i][j]+" ");

                }
                System.out.println();
            }
        }
        public void mul(int[][] y,int[][] z,int[][] temp){
            System.out.println("Multiplication : ");

            for (int i = 0; i < y.length; i++) {
                for (int j = 0; j < 3; j++) {
                    temp[i][j] = y[i][j]*z[i][j];
//                    System.out.println(temp[i][j]);
                }
        }


    }
}
