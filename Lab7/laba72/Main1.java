package laba72;
public class Main1 {
    public static void main(String[] args) throws InterruptedException {

        int[][] matrix = {
                {3, 5, 1, 7},
                {8, 2, 9, 4},
                {6, 0, 3, 2}
        };

        MaxRowThread[] threads = new MaxRowThread[matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            threads[i] = new MaxRowThread(matrix[i]);
            threads[i].start();
        }

        for (int i = 0; i < matrix.length; i++) {
            threads[i].join();
        }


        int max = threads[0].getMax();
        for (int i = 1; i < threads.length; i++) {
            if (threads[i].getMax() > max) {
                max = threads[i].getMax();
            }
        }

        System.out.println("Наибольший элемент матрицы: " + max);
    }
}
