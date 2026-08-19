public class findhighestamongrows{
    public static void main(String[] args) {
        int arr [] [] = {{10,55,30},{40,35,60},{70,24,10}};
        for(int i = 0 ; i < arr.length ; i++){
            int max = arr[i][0];
            for(int j = 1; j < arr[0].length ; j++){
                if(arr[i][j] > max){
                    max = arr[i][j];
                }
            }
            System.out.println(max);
        }
    }
}