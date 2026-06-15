import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Random random = new Random();

        int[] array = new int[10];

        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(100);
        }

        System.out.println("Початковий масив:");
        System.out.println(Arrays.toString(array));

        ArrayUtils.mergeSort(array);

        System.out.println("Відсортований масив:");
        System.out.println(Arrays.toString(array));

        int target = array[5];

        int index = ArrayUtils.binarySearch(array, target);

        if (index != -1) {
            System.out.println("Число " + target + " знайдено за індексом: " + index);
        } else {
            System.out.println("Число " + target + " не знайдено.");
        }
    }
}