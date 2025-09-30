import java.util.Scanner;

public class ArrayCreationLab{

    public static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){
        int[] scores;
        scores = new int[5];
        System.out.println("Array Length: "+scores.length);

        String[] colors = {"Red","Green","Blue"};
        for (String color : colors){
            System.out.println(color);
        }

        double[] prices = new double[3];
        prices[0] = 9.99;
        prices[1] = 14.50;
        prices[2] = 20.00;

        for (double price : prices){
            System.out.print(price+" ");
        }

        System.out.print("\nHow many favrite foods? ");
        int foodamount = scanner.nextInt();
        String[] fav_food = new String[foodamount];

        for (int i = 0; i < foodamount; i++){
            System.out.print("Enter food "+(i+1)+": ");
            fav_food[i] = scanner.next();
        }

        System.out.print("Your favorite foods are: ");
        String final_thing = fav_food[foodamount-1];
        for(String food : fav_food){
            System.out.print(food);
            if (food != final_thing){
                System.out.print(", ");
            }
        }
    }
}
