package laba73;
import java.util.LinkedList;
import java.util.Queue;

class Sklad {
    private Queue<Tovar> goods = new LinkedList<>();

    public Sklad(int[] weights) {
        for (int w : weights) {
            goods.add(new Tovar(w));
        }
    }

    public synchronized Tovar getTovar() {
        return goods.poll();
    }

}

