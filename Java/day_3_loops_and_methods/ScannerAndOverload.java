package day_3_loops_and_methods;
import java.util.Scanner;

public class ScannerAndOverload {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Soft Mini-Project: Smart Grade & CGPA / Stream Readiness Evaluator
        //updated with loop, scanner and methods

        //marks
        System.out.print("Enter Number of Subjects: ");
        int n = sc.nextInt(); //number of subjects

        double avg = averageCalc(n, sc);

        double cgpa = cgpaCalc(avg);


        char grade = gradeCalc(cgpa);


        String remark = remarkCalc(grade);


        System.out.printf("Avg: %.2f| CGPA: %.2f| Grade: %c%n", avg,cgpa,grade);
        System.out.println(remark);

        sc.close();
    }


    public static double averageCalc(int n,Scanner sc){
        int sum = 0;
        for(int i=1;i<=n;i++){
            System.out.println("Enter marks of Subject " + i + ":");
            sum+= sc.nextInt();
        }

        return (double)sum/n;
    }

    public static double cgpaCalc(double avg){
        return Math.min(10.0,avg/9.5);
    }

    public static char gradeCalc(double cgpa){
        if(cgpa>=9.0){
            return 'A';
        }
        else if(cgpa>=7.5){
            return 'B';
        }
        else if(cgpa>=6.5){
            return 'C';
        }
        else{
            return 'F';
        }
    }

    public static String remarkCalc(char grade) {
        return switch (grade) {
            case 'A' -> "WELL DONE";
            case 'B' -> "good";
            case 'C' -> "meh";
            case 'F' -> "Need improvement";
            default -> "invalid grade";
        };
    }
}

