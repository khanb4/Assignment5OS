import java.util.Arrays;
import java.util.Comparator;

public class SchedulingAlgorithms {

    static int[] pids       = {1, 2, 3, 4};
    static int[] burstTimes = {8, 5, 3, 6};

    public static void main(String[] args) {
        runFCFS();
        System.out.println();
        runSJF();
    }

    static void runFCFS() {
        int n = pids.length;
        int[] waitingTime    = new int[n];
        int[] turnaroundTime = new int[n];

        waitingTime[0] = 0;
        for (int i = 1; i < n; i++) {
            waitingTime[i] = waitingTime[i - 1] + burstTimes[i - 1];
        }
        for (int i = 0; i < n; i++) {
            turnaroundTime[i] = waitingTime[i] + burstTimes[i];
        }

        printResults("FCFS", pids, waitingTime, turnaroundTime);
    }

    static void runSJF() {
        int n = pids.length;

        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        Arrays.sort(order, Comparator.comparingInt(i -> burstTimes[i]));

        int[] waitingTime    = new int[n];
        int[] turnaroundTime = new int[n];
        int   currentTime    = 0;

        for (int idx : order) {
            waitingTime[idx]    = currentTime;
            currentTime        += burstTimes[idx];
            turnaroundTime[idx] = currentTime;
        }

        printResults("SJF", pids, waitingTime, turnaroundTime);
    }

    static void printResults(String algo, int[] pids, int[] wt, int[] tat) {
        System.out.println("------------------- " + algo + " -------------------");
        System.out.printf("%-12s | %-14s | %-16s%n",
                "Process ID", "Waiting Time", "Turnaround Time");
        System.out.println("-".repeat(48));

        double totalWT = 0, totalTAT = 0;
        for (int i = 0; i < pids.length; i++) {
            System.out.printf("%-12d | %-14d | %-16d%n", pids[i], wt[i], tat[i]);
            totalWT  += wt[i];
            totalTAT += tat[i];
        }

        System.out.println("-".repeat(48));
        System.out.printf("Average        | %-14.2f | %.2f%n",
                totalWT  / pids.length,
                totalTAT / pids.length);
    }
}
