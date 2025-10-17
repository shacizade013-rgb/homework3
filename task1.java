package homework3;
import java.util.Arrays;
import java.util.Scanner;
public class task1 {
    void main(){
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int num = scan.nextInt();
        int[] array = new int[num];
        System.out.println("Enter array elements: ");
        for(int i=0;i<num;i++){
            array[i] = scan.nextInt();
        }
        System.out.print("Array created: ");
        System.out.println(Arrays.toString(array));
        int greatestNum = 0;
        int smallestNum = array[0];
        for (int i : array){
            if (i > greatestNum){
                greatestNum = i;
            }
            if (i < smallestNum){
                smallestNum = i;
            }
        }
        System.out.println("The smallest number is: " + smallestNum);
        System.out.println("The greatest number is: " + greatestNum);
    }
}
