import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        int m = sc.nextInt();
        int n = sc.nextInt();
        
        primeMN(m,n);
        
    }
    
    static boolean prime(int a){
        for(int i = 2; i <= ((int) Math.sqrt(a)); i++){
            if (a % i == 0){
                return false;
            }
        }
        return true;
    }
    
    static void primeMN(int m, int n){
        if (m > n) System.out.println("0");
        else{
            System.out.println("the prime number are");
            for(int i = m; i < n + 1; i++){
                if (prime(i)){
                    System.out.print(i+" ");
                }
            }
        }
    }
    
    static int sumCubeMN(int m, int n){
        if (m > n) return 0;
        int ans = 0;
        for(int i = m; i < n + 1; i++){
            ans = ans + (int) Math.pow(i,3);
        }
        return ans;
    }
    
    static int productCubeMN(int m, int n){
        if (m > n) return 0;
        int ans = 1;
        for(int i = m; i < n + 1; i++){
            ans = ans * (int) Math.pow(i,3);
        }
        return ans;
    }
    
    static int factorial(int a){
        int ans = 1;
        for(int i=1; i < a + 1; i++){
            ans = ans * i;
        }
        return ans;
    }
    
    static void swap2number(int a, int b){
        System.out.println("a: "+a+"; b: "+b);
        int temp = a;
        a = b;
        b = temp;
        System.out.println("a: "+a+"; b: "+b);
    }
    
    static boolean oddOrEven(int a){
        if (a % 2 == 0) return true;
        return false;
    }
    
    static int largestof3(int a, int b, int c){
        if (a > b){
            if (a > c) return a;
            else return c;
        }
        else if (b > c){
            return b;
        }
        else{
            return c;
        }
    }
    
    static int largestof2(int a, int b){
        if (a > b) return a;
        return b;
    }
}
