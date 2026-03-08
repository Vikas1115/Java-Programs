import java.util.*;
public class EasyLRU {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of frames: ");
        int frames = sc.nextInt();
        System.out.print("Enter number of pages: ");
        int n = sc.nextInt();
        int pages[] = new int[n];
        System.out.println("Enter the page reference string:");
        for (int i = 0; i < n; i++) {
            pages[i] = sc.nextInt();
        }
        ArrayList<Integer> frame = new ArrayList<>(frames);
        int pageFaults = 0;
        for (int i = 0; i < n; i++) {
            int page = pages[i];
            if (frame.contains(page)) {
                frame.remove(Integer.valueOf(page));
                frame.add(page);
            } else {
                pageFaults++;
                if (frame.size() == frames) {
                    frame.remove(0);
                }
                frame.add(page);
            }
            System.out.print("Step " + (i + 1) + " -> Frames: ");
            for (int f : frame) {
                System.out.print(f + " ");
            }
            System.out.println();
        }
        System.out.println("\nTotal Page Faults: " + pageFaults);
        System.out.println("Total Page Hits: " + (n - pageFaults));
    }
}
