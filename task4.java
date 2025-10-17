package homework3;

public class task4 {
    void main(){
        int [] array = {12,22,9,3,123,7,15,77};
        int [] sortedArray = new int[array.length];
        int temp = 0;
        for (int i = 0; i<array.length; i++){
            int smallestElement = array[i];
            int k = i;
            for (int j = i; j<array.length; j++){
                if(array[j]<smallestElement){
                    smallestElement = array[j];
                    k = j;
                }
            }
            temp = array[i];
            array[i] = smallestElement;
            array[k] = temp;
        }
        System.out.println("Sorted Array: ");
        for (int i : array){
            System.out.print(i+ " ");
        }
        for (int i = 0; i<array.length/2; i++){
            temp = array[array.length-1-i];
            array[array.length-1-i] = array[i];
            array[i] = temp;
        }
        System.out.println("");
        System.out.println("Sorted in reversed order: ");
        for (int i: array){
            System.out.print(i+" ");
        }
    }
}
