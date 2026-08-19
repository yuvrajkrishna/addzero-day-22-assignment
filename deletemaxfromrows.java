public class deletemaxfromrows {
    public static void delete (int arr [] [] , int index , int row){
        for(int i = index ; i < arr[0].length-1; i++){
            arr[row][i] = arr[row][i+1];
        }
    }
    public static void main(String[] args) {
        int arr [] [] = {{10,55,30},{40,35,60},{70,24,10}};
        int row = arr.length;
        int col = arr[0].length;
        for(int i = 0 ; i < row; i++){
            int max = 0;
            for(int j = 1; j < col ; j++){
                if(arr[i][j] > arr[i][max]){
                    max = j ;
                }
            }
            delete(arr, max, i);
        }
        col--;
        for(int i = 0 ; i <row ; i++){
            for(int j = 0 ; j < col  ; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
