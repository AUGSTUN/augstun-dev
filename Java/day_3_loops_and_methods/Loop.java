package day_3_loops_and_methods;

public class Loop {
    public static void main(String[] args) {

        int a = 5123;
        //for loop

        for(int i=1;i<=5;i++){
           // System.out.println(a*i);
        }

        //while loop
        int digit = 0;
        while(a>0){
            a/=10;
            digit++;
        }

        //System.out.println(digit);

        //do-while loop
        int b = 0;
        do{
            b++;
            //System.out.println(b);
        }while(b<5);

        //break and continue
        for(int i=0;i<10;i++){
            if(i==3) continue;
            if(i==7) break;
            //System.out.println(i + " ");
        }

// Print the multiplication table of 7 (7 x 1 up to 7 x 10) using a for loop.

        for(int i=1;i<11;i++){
           // System.out.println(7*i);
        }

// Sum all even numbers from 1 to 20 (skipping odd numbers with continue).
        int c = 1;
        int sum=0;
        while(c<21){
            if(c%2==0) sum +=c;
            c++;
        }
        System.out.println(sum);

// Reverse a number like int n = 456; using a while loop (rev = rev * 10 + (n % 10); n /= 10;).
        int n = 1200;
        int rev = 0;
        while(n!=0){
            rev = rev*10 + (n%10);
            n/=10;
        }
        System.out.println(rev);


    }
}
