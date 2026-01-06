package sorting;

public class Sorting {

    public static <T extends Comparable<T>> void selectionSort(T[] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i].compareTo(array[j]) > 0) {
                    T min = array[j];
                    array[j] = array[i];
                    array[i] = min;
                }
            }
        }
    }
}
