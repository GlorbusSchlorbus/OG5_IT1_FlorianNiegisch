package sortieralgorithmen;

public class Insertionsort {

    public static void insertionSort(long[] array) {
        // Durchlaufe jedes Element des Arrays, beginnend mit dem zweiten 
        
for (int i = 1; i < array.length; i++) {
            long help = array[i]; 
            int j = i - 1;

            // Verschiebe Elemente, die größer als das aktuelle Element 
            while (j >= 0 && array[j] > help) {
                array[j + 1] = array[j];
                j--;
            }
            // Setze das aktuelle Element an die richtige Position
            array[j + 1] = help;
        }
    }

    public static void main(String[] args) {
        long[] array = {38, 27, 43, 3, 9, 82, 10};
        insertionSort(array);

        // Ausgabe des sortierten Arrays
        for (long num : array) {
            System.out.print(num + " ");
        }
    }
}
