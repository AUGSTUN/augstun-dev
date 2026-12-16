package day_2_operators_control_flow;

public class Operator {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        //Arithmetic Operator

        System.out.println(a+b); //add
        System.out.println(a-b); //sub
        System.out.println(a*b); //multi
        System.out.println(a/b); //div
        System.out.println(a%b); //modulo

        //Unary

        System.out.println(a++); //Postfix
        System.out.println(a--);
        System.out.println(++a); //Prefix
        System.out.println(--a);

        //Compound Operator

        a+=5;
        a-=5;
        a*=5;
        a/=5;
        a%=5;

        //Relation Operator
        //==,1=,<,<=,>.>=

        //Logical Operator
        //&&, ||, !

        //Ternary Operator
        int age = 18;
        String status = (age>=18) ? "Adult":"Minor";
    }
}
