package homework3;
import java.util.Scanner;
public class task5 {
    void main(){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = scan.next();
        String invertedStr = "";
        for(int i = str.length()-1; i > -1; i--){
            invertedStr = invertedStr + str.charAt(i);
        }
        System.out.println("Inverted string: ");
        System.out.print(invertedStr);
    }
}
