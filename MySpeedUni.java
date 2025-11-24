import Speed.DataStructure;
import Speed.RunTime;
import Speed.Sort;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MySpeedUni {

    public static void main(String[] args) throws Exception {

        RunTime rt = new RunTime();
        DataStructure ds = new DataStructure();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("+++++++++++++++++++Welcome to Uni-Processing Environment++++++++++++++++++++");
        System.out.println("Enter size of array");
        int size = Integer.parseInt(br.readLine());

        System.out.println("Enter upper bound and lower bound (limit) of random numbers entered in the array");
        int min = Integer.parseInt(br.readLine());
        int max = Integer.parseInt(br.readLine());

        ds.initArrayRandom(size, min, max);

        Sort sortObj = new Sort(ds, "selection");
        sortObj.setStart(0);
        sortObj.setEnd(size);

        rt.startTimer();

        Thread t = new Thread(sortObj);
        t.start();
        t.join();

        System.out.print("Runtime in millisecond is ");
        rt.stopTimer();
    }
}
