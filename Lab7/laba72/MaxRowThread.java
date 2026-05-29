package laba72;
class MaxRowThread extends Thread {
    private int[] row;
    private int max;

    public MaxRowThread(int[] row) {
        this.row = row;
        this.max = row[0];
    }

    @Override
    public void run() {
        for (int value : row) {
            if (value > max) {
                max = value;
            }
        }
    }

    public int getMax() {
        return max;
    }
}