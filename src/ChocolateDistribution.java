import java.util.Scanner;

public class ChocolateDistribution {

    // TODO 1: Implement Merge Sort.
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    // TODO 2: Merge two sorted subarrays.
    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftArr = new int[n1];
        int[] rightArr = new int[n2];

        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0;
        int k = left;

        while (i < n1 && j < n2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }

    // TODO 3: Find the minimum difference.
    public static int[] findMinDifference(int[] arr, int m) {
        int n = arr.length;

        if (m <= 0 || m > n) {
            return null;
        }

        mergeSort(arr, 0, n - 1);

        int minDifference = Integer.MAX_VALUE;
        int startIndex = 0;

        for (int i = 0; i <= n - m; i++) {
            int diff = arr[i + m - 1] - arr[i];
            if (diff < minDifference) {
                minDifference = diff;
                startIndex = i;
            }
        }

        int[] selectedPackets = new int[m];
        for (int i = 0; i < m; i++) {
            selectedPackets[i] = arr[startIndex + i];
        }

        return selectedPackets;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter total number of chocolate packets: ");
        int n = scanner.nextInt();

        int[] packets = new int[n];
        System.out.println("Enter the chocolates in each packet:");
        for (int i = 0; i < n; i++) {
            packets[i] = scanner.nextInt();
        }

        System.out.print("Enter number of students: ");
        int m = scanner.nextInt();

        int[] result = findMinDifference(packets, m);

        if (result == null) {
            System.out.println("Invalid number of students!");
        } else {
            int minDiff = result[m - 1] - result[0];
            System.out.print("Selected packets: [");
            for (int i = 0; i < result.length; i++) {
                System.out.print(result[i]);
                if (i < result.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
            System.out.println("Minimum difference: " + minDiff);
        }

        scanner.close();
    }
}

