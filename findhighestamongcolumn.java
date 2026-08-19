public class findhighestamongcolumn {
    public static void main(String[] args) {
        int arr [] [] = {{10,55,30},{40,35,60},{70,24,10}};
        for(int i = 0 ; i < arr[0].length ; i++){
            int max = arr[i][0];
            for(int j = 0 ; j < arr.length ; j++){
                if(arr[j][i] > max){
                    max = arr[j][i];
                }
            }
            System.out.println(max);
        }
    }
}
