package Gini_Purity_Calc1;
import java.util.Scanner;

public class test1 {
    public static void main(String[] args){
        giniCalc();
        Boolean repeatCheck = true;
        while(repeatCheck == true){
            if(repeatCheck(repeatCheck)){
                giniCalc();
            }else{
                repeatCheck = false;
            }
        }
    }

    public static void giniCalc(){
        Scanner inputObject = new Scanner(System.in);
        System.out.println("This program will calculate purity measures for a leaf node \nand display the GINI score and other values calculated\n");

        System.out.println("Please enter the number of objects in this leaf node for type I");
        String Type1Input = inputObject.nextLine();
        double Type1 = Integer.parseInt(Type1Input);

        System.out.println("Please enter the number of objects in this leaf node for type II");
        String Type2Input = inputObject.nextLine();
        double Type2 = Integer.parseInt(Type2Input);

        double amount = Type1 + Type2;

        double Gini = (Math.pow((Type1 / amount), 2) + Math.pow((Type2 / amount), 2));
        double Entropy = entropyCalc(Type1, Type2, amount);
        System.out.print("The gini score for this node is ");
        System.out.printf("%.3f", Gini);
        System.out.println();
        System.out.print("The Entropy value for this node is ");
        System.out.printf("%.3f", Entropy);
        System.out.println();
    }

    public static Boolean repeatCheck(Boolean check){
        Scanner inputObject = new Scanner(System.in);
        System.out.println("Would you like to calculate again? (Y/N): ");
        String recursion = inputObject.nextLine();
        System.out.println();
        if(recursion.equals("N")){
            check = false;
            return check;
        }else{
            return check;
        }
    }

    //Calculate the entropy score for given child nodes
    public static Double entropyCalc(double type1, double type2, double total){
        return -1 * ((type1/total) * log2(type1,total) + (type2/total) * log2(type2,total));
    }

    //helper to entropyCalc, calculates for log base 2
    private static Double log2(double type, double total){
        return Math.log(type/total) / Math.log(2);
    }
}
