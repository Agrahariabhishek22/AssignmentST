import Speed.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MyBubbleUni {

    public static void main(String[] args) throws Exception {

        MyRunTime rt = new MyRunTime();
        MyDataStructure ds = new MyDataStructure();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("+++++ Bubble Sort - Uni Processing +++++");
        System.out.println("Enter size of array:");
        int size = Integer.parseInt(br.readLine());

        System.out.println("Enter min and max:");
        int min = Integer.parseInt(br.readLine());
        int max = Integer.parseInt(br.readLine());

        ds.initArrayRandom(size, min, max);

        MySort sorter = new MySort(ds, "bubble");
        sorter.setStart(0);
        sorter.setEnd(size);

        rt.startTimer();
        Thread t = new Thread(sorter);
        t.start();
        t.join();
        System.out.print("Runtime (ms): ");
        rt.stopTimer();
    }
}
