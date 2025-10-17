package homework3;

public class task2 {
    void main(){
        int [][] array2D = {
                {1,2,3},
                {11,22,33},
                {111,222,333},
        };
        int totalMainDiagonal = 0;
        for (int i = 0; i < array2D.length; i++){
            for (int j = 0; j < array2D.length; j++){
                if (i == j){
                    totalMainDiagonal = totalMainDiagonal + array2D[i][j];
                }
            }
        }
        int totalOtherDiagonal = 0;
        int j = 0;
        for (int i = array2D.length-1; i > -1; i--){
            totalOtherDiagonal = totalOtherDiagonal + array2D[i][j];
            j += 1;
        }
        System.out.println("The total of main diagonal is " + totalMainDiagonal);
        System.out.println("The total of other diagonal is " + totalOtherDiagonal);
        System.out.println("Note: This code could work for 4x4, 5x5, 6x6 etc. sized arrays too");
    }
}
