import Speed.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MyBubbleMulti {

    public static void main(String[] args) throws Exception {

        MyRunTime rt = new MyRunTime();
        MyDataStructure ds = new MyDataStructure();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("+++++ Bubble Sort - Parallel Processing +++++");
        System.out.println("Enter size of array:");
        int size = Integer.parseInt(br.readLine());

        System.out.println("Enter chunk size:");
        int chunkSize = Integer.parseInt(br.readLine());

        System.out.println("Enter min and max:");
        int min = Integer.parseInt(br.readLine());
        int max = Integer.parseInt(br.readLine());

        ds.initArrayRandom(size, min, max);

        int totalChunks = (int) Math.ceil((double) size / chunkSize);

        Thread[] threads = new Thread[totalChunks];
        MySort[] tasks = new MySort[totalChunks];

        rt.startTimer();

        for (int i = 0; i < totalChunks; i++) {

            int start = i * chunkSize;
            int end = Math.min(start + chunkSize, size);

            tasks[i] = new MySort(ds, "bubble");
            tasks[i].setStart(start);
            tasks[i].setEnd(end);

            threads[i] = new Thread(tasks[i]);
            threads[i].start();
        }

        for (Thread t : threads) t.join();

        // merge chunks
        int currentEnd = chunkSize;

        while (currentEnd < size) {
            int nextEnd = Math.min(currentEnd + chunkSize, size);

            MySort merge = new MySort(ds, "merge");
            merge.setStart(0);
            merge.setMid(currentEnd);
            merge.setEnd(nextEnd);

            Thread t = new Thread(merge);
            t.start();
            t.join();

            currentEnd = nextEnd;
        }

        System.out.print("Runtime (ms): ");
        rt.stopTimer();
    }
}
