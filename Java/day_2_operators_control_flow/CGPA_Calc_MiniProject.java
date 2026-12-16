package day_2_operators_control_flow;

public class CGPA_Calc_MiniProject {
    public static void main(String[] args) {
        //Soft Mini-Project: Smart Grade & CGPA / Stream Readiness Evaluator

        //marks
        int sub1 = 80;
        int sub2 = 70;
        int sub3 = 60;

        double avg = (sub1+sub2+sub3)/3.0;

        double cgpa = Math.min(10.0,avg/9.5);


        char grade;
        if(cgpa>=9.0){
            grade = 'A';
        }
        else if(cgpa>=7.5){
            grade = 'B';
        }
        else if(cgpa>=6.5){
            grade = 'C';
        }
        else{
            grade = 'F';
        }


        String remark = switch(grade){
            case 'A'-> "WELL DONE";
            case 'B'-> "good";
            case 'C'-> "meh";
            case 'F'-> "Need improvement";        
            default -> "invalid grade";        
        };


        System.out.printf("Avg: %.2f| CGPA: %.2f| Grade: %c%n", avg,cgpa,grade);
        System.out.println(remark);



    }
}
