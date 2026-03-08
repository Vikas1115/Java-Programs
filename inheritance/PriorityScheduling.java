import java.util.Scanner;
class Process {
    int pid;      // Process ID
    int bt;       // Burst Time
    int priority; // Priority
    int wt;       // Waiting Time
    int tat;      // Turnaround Time
}
public class PriorityScheduling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        Process[] p = new Process[n];
        for (int i = 0; i < n; i++) {
            p[i] = new Process();
            System.out.println("\nEnter details for process " + (i + 1) + ":");
            p[i].pid = i + 1;
            System.out.print("Burst Time: ");
            p[i].bt = sc.nextInt();
            System.out.print("Priority (lower number = higher priority): ");
            p[i].priority = sc.nextInt();
        }
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (p[j].priority < p[i].priority) {
                    Process temp = p[i];
                    p[i] = p[j];
                    p[j] = temp;
                }
            }
        }
        p[0].wt = 0;
        for (int i = 1; i < n; i++) {
            p[i].wt = 0;
            for (int j = 0; j < i; j++) {
                p[i].wt += p[j].bt;
            }
        }
        for (int i = 0; i < n; i++) {
            p[i].tat = p[i].bt + p[i].wt;
        }
        float avg_wt = 0, avg_tat = 0;
        for (int i = 0; i < n; i++) {
            avg_wt += p[i].wt;
            avg_tat += p[i].tat;
        }
        avg_wt /= n;
        avg_tat /= n;
        System.out.println("\nProcess\tBT\tPriority\tWT\tTAT");
        for (int i = 0; i < n; i++) {
            System.out.println(p[i].pid + "\t" + p[i].bt + "\t" + p[i].priority + "\t\t" + p[i].wt + "\t" + p[i].tat);
        }

        System.out.printf("\nAverage Waiting Time: %.2f", avg_wt);
        System.out.printf("\nAverage Turnaround Time: %.2f\n", avg_tat);
    }
}
