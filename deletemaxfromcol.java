public class deletemaxfromcol {
    public static void delete(int arr[][], int index, int col) {
        for (int i = index; i < arr.length - 1; i++) {
            arr[i][col] = arr[i+1][col];
        }
    }

    public static void main(String[] args) {
        int arr[][] = { { 10, 55, 30 }, { 40, 35, 60 }, { 70, 24, 10 } };
        int row = arr.length;
        int col = arr[0].length;
        for (int i = 0; i < col; i++) {
            int max = 0;
            for (int j = 1; j < row; j++) {
                if (arr[j][i] > arr[max][i]) {
                    max = j;
                }
            }
            delete(arr, max, i);
        }
        row--;
        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }
    }
}
