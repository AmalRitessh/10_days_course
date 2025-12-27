import java.util.*;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        String password = sc.nextLine();
        System.out.println(CheckPass(password));
    }
    
    public static String CheckPass(String passwd){
        boolean upper = false;
        boolean lower = false;
        boolean digit = false;
        boolean special_char = false; // !@#$%^&*
        int passwd_len = 0;
        
        for(int i = 0; i < passwd.length(); i++){
            char ch = passwd.charAt(i);
            if ((int)ch >= 65 && (int)ch <= 90){
                upper = true;
            }
            else if ((int)ch >= 97 && (int)ch <= 122){
                lower = true;
            }
            else if ((int)ch >= 48 && (int)ch <= 57){
                digit = true;
            }
            else if (
                (int)ch == 33 || 
                (int)ch == 42 ||
                (int)ch == 64 ||
                (int)ch == 94 ||
                ((int)ch >= 35 && (int)ch <= 38)
                )
            {
                special_char = true;
            }
            passwd_len++;
        }
        
        int count = 0;
        if (passwd_len >= 8) count++;
        if (upper) count++;
        if (lower) count++;
        if (digit) count++;
        if (special_char) count++;
        
        if (count == 5) return "Strong Password";
        else if (count == 3 || count == 4) return "Moderate Password";
        else return "Weak Password";
    
    }
}