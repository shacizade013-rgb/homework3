package homework3;
import java.util.Scanner;
public class task7 {
    void main(){
        Scanner scan = new Scanner(System.in);
        System.out.print("Please enter a string: ");
        String str = scan.next();
        str = str.toUpperCase();
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        for (int i = 0; i < alphabet.length(); i++){
            int counter = 0;
            for(int j = 0; j<str.length(); j++){
                if(alphabet.charAt(i)==str.charAt(j)){
                    counter = counter + 1;
                }
            }
            if(counter>0){
                System.out.println(alphabet.charAt(i)+" - "+ counter);
            }
        }
        System.out.print("Note: this code only counts characters in english alphabet");
    }
}
