package sortito;

public class Bubble {
	public static long[] bubblesort(long[] liste) {
		int counter = 0;
		for (int i = 0; i < liste.length; i++) {
			if (i != liste.length-1) {
				if(liste[i] > liste[i+1]) {
					counter = counter + 1;
					long a = liste[i];
					liste[i] = liste[i+1];
					liste[i+1] = a;
				}
			}
		if (counter > 0) {
			bubblesort(liste);
		}
		}
		return liste;
}
}
