package Speed;

import java.util.Random;

public class MyDataStructure {

    double[] a;
    int size;

    public void setArray(double[] arr) {
        this.a = arr;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public double[] getArray() {
        return this.a;
    }

    public int getSize() {
        return this.size;
    }

    public void initArrayRandom(int size, int min, int max) {
        this.a = new double[size];
        Random rand = new Random();

        for (int i = 0; i < size; i++) {
            this.a[i] = (double) rand.nextInt(min, max);
        }

        this.size = this.a.length;
    }

    public void displayArray() {
        for (int i = 0; i < this.size; i++) {
            System.out.print(this.a[i] + " ");
        }
        System.out.println();
    }

    public void displayArrayln() {
        for (int i = 0; i < this.size; i++) {
            System.out.println(this.a[i]);
        }
        System.out.println();
    }
}
