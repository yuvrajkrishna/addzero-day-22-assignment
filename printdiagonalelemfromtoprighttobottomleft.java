public class printdiagonalelemfromtoprighttobottomleft {
    public static void main(String[] args) {
        int arr[][] = { { 1,2,3}, { 4,5,6}, { 7,8,9 } };
        int col = arr[0].length;
        int i = col-1;
        int j = 0 ;
        while(i >= 0){
            System.out.println(arr[j][i]);
            // System.out.println(j+" "+i);
            j++;
            i--;
        }
    }
}
