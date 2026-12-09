package fibonacciUndSumme;

import java.io.Closeable;
import java.util.Scanner;

public class Rekursionski {
	
	public static int summe(int n) {
		if (n == 0) {
			return 0;
		} else {
			return n + summe(n -1);
		}
	}
		
		public static int fibo(int n, int e, int j) {
			if (n == 0) {
				return e;
				
			} else {
				return fibo(n-1, e + j, j = e);
			}
			}
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Bitte Variable n eingeben");
		int eingabe = scanner.nextInt();
		System.out.println("Methode summe(): " + summe(eingabe));
		System.out.println("Methode fibo(): " + fibo(eingabe, 0, 1));
	}

}
