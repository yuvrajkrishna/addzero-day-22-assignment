public class sumofalldiagonal {

    public static void main(String[] args) {

        int arr[][] = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        int col = arr[0].length;

        int sum = 0;
        int i = 0;
        int mid = col / 2;

        // Main diagonal
        while (i < col) {

            if (i != mid || col % 2 == 0) {
                sum += arr[i][i];
            }

            i++;
        }

        // Secondary diagonal
        i = 0;
        int j = col - 1;

        while (i < col && j >= 0) {

            if (i != mid || col % 2 == 0) {
                sum += arr[i][j];
            }

            i++;
            j--;
        }

        // Add center only for odd matrix
        if (col % 2 != 0) {
            sum += arr[mid][mid];
        }

        System.out.println(sum);
    }
}