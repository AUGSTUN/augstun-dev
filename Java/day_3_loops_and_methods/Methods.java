package day_3_loops_and_methods;
import java.util.Scanner;

public class Methods {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(isEven(4));
        printTable(5);
        System.out.println(readName(sc));
        sc.close();
    }

    public static boolean isEven(int num) {
        return num % 2 == 0;
    }


    public static void printTable(int num){
        for(int i=1;i<=10;i++){
            System.out.println(i*num);
        }
    }

    public static String readName(Scanner sc){
        System.out.println("Enter ur name!");
        return sc.next();
    
    }


    //method overloading
    public static int add(int a, int b) {
    return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static double add(double a, double b) {
        return a + b;
    }

}
