package laba71;
public class Main {
    public static void main(String[] args) throws InterruptedException {

        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        int mid = array.length / 2;

        SumThread t1 = new SumThread(array, 0, mid);
        SumThread t2 = new SumThread(array, mid, array.length);

        t1.start();
        t2.start();


        t1.join();
        t2.join();

        long result = t1.getSum() + t2.getSum();
        System.out.println("Сумма массива: " + result);
    }
}

