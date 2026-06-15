

package work2.bodymassindex;

import java.util.*;
public class BodyMassIndex {

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter your bmi");
        double bmi =s.nextDouble();
        
        if (bmi<18.5){
            System.out.println("Underweight");
        }else if(bmi>=18.5&&bmi<25.0){
            System.out.println("Normal");
        }else if(bmi>=25.0&&bmi<30.0){
            System.out.println("Overweight");
        }else if (30.0<=bmi){
            System.out.println("Obese");
        }
    }
}
