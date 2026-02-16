
import java.util.Scanner;

public class test2{

        public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        boolean userFinish = false;
        while(userFinish == false){
            firstPromt();
            askQuestion1();
            int firstInt = scan.nextInt();
            askQuestion2();
            int secondInt = scan.nextInt();
            float giniScore = giniCalc(firstInt, secondInt);
            System.out.println("The Gini score for this node is " + giniScore);
            System.out.println("would you like to do another test? y/n");
            String userInput = scan.next();
            if(userInput.equals("n")){
                userFinish = true;
            }
        }
        System.out.println("Finished program");
    }         
    public static void firstPromt(){
        System.out.println("This program will calculate purity measures for a leaf node");
        System.out.println("and display the Gini score and other values calculated.");
    }
    public static void askQuestion1(){
        System.out.println("Please enter the number of objects in this leaf node of type I");
    }
        public static void askQuestion2(){
        System.out.println("Please enter the number of objects in this leaf node of type II");
    }
    public static float giniCalc(int x, int y){
        int tot = x + y;
        float firstNum = (float)x / tot;
        firstNum = firstNum * firstNum;
        float secondNum = (float)y / tot;
        secondNum = secondNum * secondNum;
        float giniNum = firstNum + secondNum;
        return giniNum;
    }
}