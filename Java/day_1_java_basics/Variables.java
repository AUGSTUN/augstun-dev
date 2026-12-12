package day_1_java_basics;

public class Variables {
    public static void main(String[] args) {
    //Integers - byte, short, int, long
    //Binary(2), Octal(8), Hexadecimal(16) number System
    //byte b = 5; //decimal
    //byte b = 0b101; //binary
    //byte b = 05; //octal 0-7
    byte b = 0X5; //hexadecimal
    short s = 10;
    int i = 4000;
    long l = 10000;


    //real numbers
    float f = 10.54f; //single precision
    double d = 23.5675; //double precision --> standsrd way


    //characters
    char c = 'a'; //'a' -> integer --> binary --> store

    //boolean
    boolean bool = false;


    System.out.println("Integer values -->" + b + " , " + s + " , " + i + " , " + l);
    System.out.println("Decimal values -->" + f + " , " + d);
    System.out.println("Character values -->" + c);
    System.out.println("Boolean values -->" + bool);
    }
}
