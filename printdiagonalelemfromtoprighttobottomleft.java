public class printdiagonalelemfromtoprighttobottomleft {
    public static void main(String[] args) {
        int arr[][] = { { 1,2,3}, { 4,5,6}, { 7,8,9 } };
        int sum = arr.length-1;
        for(int i = 0 ; i < arr.length ; i++){
            for(int j = 0 ; j < arr[0].length ; j++){
                if(sum == i+j){
                    System.out.println(arr[i][j]);
                }
            }
        }
    }
}
