package homework3;

public class task3 {
    void main(){
        int [][][] cube ={
                {
                        {0,5,10},
                        {2,4,6},
                        {1,2,3}
                },
                {
                        {1,11,111},
                        {8,10,2},
                        {5,7,9}
                }
        };
        System.out.print("Numbers greater than 6 are: ");
        for (int i = 0; i < cube.length; i++){
            for (int j = 0; j < cube[0].length; j++){
                for (int k = 0; k < cube[0][0].length; k++){
                    if (cube[i][j][k] > 6){
                        System.out.print(cube[i][j][k]+ ", ");
                    }
                }
            }
        }
    }
}
