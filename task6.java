package homework3;
import java.util.Scanner;
public class task6 {
    void main(){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = scan.next();
        String invertedStr = "";
        for(int i = str.length()-1; i > -1; i--){
            invertedStr = invertedStr + str.charAt(i);
        }
        if(str.equals(invertedStr)){
            System.out.println("This string is a palindrome: " + str);
        }
        else{
            System.out.println("This string is not a palindrome");
        }
        System.out.println("Note: this code is case sensitive");
    }
}
