package sortito;

import java.util.Random;

public class SortieralgorithmenTest {
	public static void main(String[] args) {
		long[] bob = new long[8];
		bob[0] = 4;
		bob[1] = 0;
		bob[2] = 7;
		bob[3] = 1;
		bob[4] = 2;
		bob[5] = 5;
		bob[6] = 3;
		bob[7] = 6;
		for (int i = 0; i < bob.length; i++) {
			System.out.println("Index " + i + " vor Sort: " + bob[i]);
		}
		Bubble.bubblesort(bob);
		for (int i = 0; i < bob.length; i++) {
			System.out.println("Index " + i + " nach Sort: " + bob[i]);
	}
	}
}
