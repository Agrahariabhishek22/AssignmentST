package Speed;

public class MySort implements Runnable {

    int start, mid, end;
    String sorttype;
    MyDataStructure ds;

    public MySort(MyDataStructure ds, String sorttype) {
        this.ds = ds;
        this.sorttype = sorttype;
    }

    public void setStart(int start) {
        this.start = start;
    }

    public void setMid(int mid) {
        this.mid = mid;
    }

    public void setEnd(int end) {
        this.end = end;
    }

    // ********** Selection Sort **********
    public void selectionSort() {
        for (int i = start; i < end; i++) {
            int minPos = i;
            for (int j = i + 1; j < end; j++) {
                if (ds.a[j] < ds.a[minPos]) {
                    minPos = j;
                }
            }
            double temp = ds.a[minPos];
            ds.a[minPos] = ds.a[i];
            ds.a[i] = temp;
        }
    }

    // ********** Bubble Sort **********
    public void bubbleSort() {
        for (int i = start; i < end - 1; i++) {
            for (int j = start; j < end - (i - start) - 1; j++) {
                if (ds.a[j] > ds.a[j + 1]) {
                    double temp = ds.a[j];
                    ds.a[j] = ds.a[j + 1];
                    ds.a[j + 1] = temp;
                }
            }
        }
    }

    // ********** Merge **********
    public void merge() {
        double[] temp = new double[end - start];
        int i = start, j = mid, k = 0;

        while (i < mid && j < end) {
            if (ds.a[i] <= ds.a[j]) temp[k++] = ds.a[i++];
            else temp[k++] = ds.a[j++];
        }

        while (i < mid) temp[k++] = ds.a[i++];
        while (j < end) temp[k++] = ds.a[j++];

        for (int x = 0; x < temp.length; x++) {
            ds.a[start + x] = temp[x];
        }
    }

    @Override
    public void run() {
        if (sorttype.equalsIgnoreCase("bubble")) bubbleSort();
        else if (sorttype.equalsIgnoreCase("selection")) selectionSort();
        else if (sorttype.equalsIgnoreCase("merge")) merge();
    }
}
