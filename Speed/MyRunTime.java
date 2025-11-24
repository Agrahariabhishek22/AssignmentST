package Speed;

public class MyRunTime {

    double starttime;
    double stoptime;

    public void startTimer() {
        this.starttime = System.currentTimeMillis();
    }

    public void stopTimer() {
        this.stoptime = System.currentTimeMillis();
        System.out.println(this.stoptime - this.starttime);
    }
}
