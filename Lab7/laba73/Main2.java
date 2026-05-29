package laba73;
public class Main2 {
    public static void main(String[] args) {

        int[] weights = {40, 30, 50, 20, 60, 10, 40, 50};
        Sklad sklad = new Sklad(weights);

        Gruzchik g1 = new Gruzchik(sklad, "Грузчик 1");
        Gruzchik g2 = new Gruzchik(sklad, "Грузчик 2");
        Gruzchik g3 = new Gruzchik(sklad, "Грузчик 3");

        g1.start();
        g2.start();
        g3.start();


    }
}

