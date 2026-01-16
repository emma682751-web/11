package h2;

public class H2_main {
	private static int[] cache = new int[1000];
	
	public static void main(String[] args) {
		benchmark(5);
	}
	
	public static void benchmark(int n) {
		long a, b;
		
		a = System.nanoTime();
		fibonacci(n);
		b = System.nanoTime();
		System.out.println("Result (fibonacci): " + fibonacci(n));
		System.out.println("Elapsed nanoseconds (fibonacci): " + (b - a));
		
		cache = new int[1000];
		
		a = System.nanoTime();
		fibonacciCached(n);
		b = System.nanoTime();
		System.out.println("Result (fibonacciCached): " + fibonacciCached(n));
		System.out.println("Elapsed nanoseconds (fibonacciCached): " + (b - a));
		
		a = System.nanoTime();
		fibonacciIterativ(n);
		b = System.nanoTime();
		System.out.println("Result (fibonacciIterativ): " + fibonacciIterativ(n));
		System.out.println("Elapsed nanoseconds (fibonacciIterativ): " + (b - a));
	}
	
	public static int fibonacci(int n) {
		if (n <= 2) {
			return 1;
		}
		return fibonacci(n - 1) + fibonacci(n - 2);
	}
	
	public static int fibonacciCached(int n) {
		if (n <= 2) {
			return 1;
		}
		if (cache[n] != 0) {
			return cache[n];
		} else {
		cache[n] = fibonacciCached(n - 1) + fibonacciCached(n - 2);
		}
		return cache[n];
	}
	
	public static int fibonacciIterativ(int n) {
		int f = 0;
		int fn = 1;
		int fnn = 1;
		
		if (n <= 2) {
			return 1;
		} else {
			for (int i = 3; i <= n; i++) {
				f = fn + fnn;
				fnn = fn;
				fn = f;
			}
		}
		return f;
	}
}
