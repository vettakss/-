package laba73;
class Gruzchik extends Thread {
    private Sklad sklad;
    private static int currentWeight = 0;

    public Gruzchik(Sklad sklad, String name) {
        super(name);
        this.sklad = sklad;
    }

    @Override
    public void run() {
        while (true) {
            Tovar t;

            synchronized (Gruzchik.class) {


                t = sklad.getTovar();
                if (t == null) break;

                if (currentWeight + t.weight > 150) {
                    System.out.println("Набрано 150 кг.Грузчики едут разгружаться");
                    currentWeight = 0;
                }

                currentWeight += t.weight;
                System.out.println(getName() + " взял товар " + t.weight +
                        " кг (всего: " + currentWeight + " кг)");
            }
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
