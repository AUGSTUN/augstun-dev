package day_2_operators_control_flow;

public class ControlFlow {
    public static void main(String[] args) {
        int score = 70;
        

        //if, else if, else
        if(score>=90){ 
            System.err.println("Grade A");
        }
        else if(score>=80 && score<=89) {
            System.err.println("Grade B");
        }
        else{
            System.out.println("FAIL");
        }

        //switch
        int day = 2;
        String type = switch(day){
            // case 1:
            // case 7: 
            //     type = "weekend";
            //     break;                  //old method
            case 1,7 -> "Weekend";
            case 2,3,4,5,6 -> "Weekday"; 
            default -> "Invalid Day";  
        };
    }
}
