// booking general 50 rs, more than 60 age 30rs, below 12 yesrs 20rs. if total price  is more than 500 you discound 5% form total price

import java.util.*;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("enter no of tickets: ");
        int no_of_tickets = sc.nextInt();
        
        int[] arr = new int[no_of_tickets];
        
        for(int i=0; i<no_of_tickets; i++){
            System.out.print("enter age: ");
            arr[i] = sc.nextInt();
        }
        
        int total = 0;
        for(int i=0; i<no_of_tickets; i++){
            if (arr[i] >= 60){
                total = total + 30;
            }
            else if (arr[i] <= 12){
                total = total + 20;
            }
            else{
                total = total + 50;
            }
        }
        
        if (total < 500) System.out.println("total: " + total);
        else System.out.println("total: " + total * 0.05);
        
    }
}

