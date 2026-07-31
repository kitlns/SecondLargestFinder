import java.util.Scanner;

public class SecondLargestFinder {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = null;

        do {
            System.out.print("Enter the number of elements in the array: ");
            int n = scanner.nextInt();

            if (n <= 0) {
                System.out.println("The number of elements must be greater than 0. Please try again.");
                continue;
            }

            array = new int[n];
            System.out.println("Enter the elements of the array:");

            for (int i = 0; i < n; i++) {
                array[i] = scanner.nextInt();
            }

        } while (array == null);

        int secondLargestIndex = findSecondLargest(array);

        if (secondLargestIndex == -1) {
            System.out.println("There is no second largest element in the array.");
        } else {
            System.out.println("The second largest element is " + array[secondLargestIndex] +
                               " at position " + (secondLargestIndex + 1));
        }
    }

    public static int findSecondLargest(int[] array) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        int secondLargestIndex = -1;

        for (int i = 0; i < array.length; i++) {
            if (array[i] > largest) {
                secondLargest = largest;
                secondLargestIndex = i - 1;
                largest = array[i];
            } else if (array[i] > secondLargest && array[i] < largest) {
                secondLargest = array[i];
                secondLargestIndex = i;
            }
        }

        return secondLargestIndex;
    }
}
