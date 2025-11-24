import Speed.DataStructure;
import Speed.RunTime;
import Speed.Sort;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MySpeedMulti {

    public static void main(String[] args) throws Exception {

        RunTime rt = new RunTime();
        DataStructure ds = new DataStructure();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("+++++++++++++++++++Welcome to Parallel Processing Environment++++++++++++++++++++");
        
        System.out.println("Enter size of array");
        int size = Integer.parseInt(br.readLine());

        System.out.println("Enter chunk size (middle value)");
        int chunkSize = Integer.parseInt(br.readLine());

        System.out.println("Enter upper bound and lower bound (limit) of random numbers entered in the array");
        int min = Integer.parseInt(br.readLine());
        int max = Integer.parseInt(br.readLine());

        ds.initArrayRandom(size, min, max);

        // Calculate number of chunks
        int totalChunks = (int) Math.ceil((double) size / chunkSize);

        Thread[] threads = new Thread[totalChunks];
        Sort[] sortTasks = new Sort[totalChunks];

        rt.startTimer();

        // Create threads for each chunk
        for (int i = 0; i < totalChunks; i++) {
            int start = i * chunkSize;
            int end = Math.min(start + chunkSize, size); // last chunk adjusts automatically

            sortTasks[i] = new Sort(ds, "selection");
            sortTasks[i].setStart(start);
            sortTasks[i].setEnd(end);

            threads[i] = new Thread(sortTasks[i]);
            threads[i].start();
        }

        // Wait for all chunk threads to finish
        for (Thread t : threads) {
            t.join();
        }

        // Merge chunks iteratively
        int currentStart = 0;
        int currentEnd = chunkSize;

        while (currentEnd < size) {

            int nextEnd = Math.min(currentEnd + chunkSize, size);

            Sort mergeTask = new Sort(ds, "merge");
            mergeTask.setStart(currentStart);
            mergeTask.setMid(currentEnd);
            mergeTask.setEnd(nextEnd);

            Thread mergeThread = new Thread(mergeTask);
            mergeThread.start();
            mergeThread.join();

            currentEnd = nextEnd;
        }

        System.out.print("Runtime in millisecond is ");
        rt.stopTimer();
    }
}
