import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Driver {
	public static void main(String [] args) throws FileNotFoundException, IOException {
		Polynomial p = new Polynomial();
		System.out.println(p.evaluate(3));
		
		double [] c1 = {6,5};
		int[] d1 = {0, 3};
		Polynomial p1 = new Polynomial(c1, d1);
		
		double [] c2 = {-2,-9};
		int[] d2 = {2, 4};
		Polynomial p2 = new Polynomial(c2, d2);
		
		Polynomial s = p1.add(p2);
		System.out.println("s(0.1) = " + s.evaluate(0.1));
		if(s.hasRoot(1))
			System.out.println("1 is a root of s");
		else
			System.out.println("1 is not a root of s");
		
		// Test multiply
		Polynomial q = p1.multiply(p2);
		System.out.println("q(2) = " + q.evaluate(2));
		
		// Test file constructor
		Polynomial fromFile = new Polynomial(new File("input.txt"));
		System.out.println("fromFile(2) = " + fromFile.evaluate(2));
		
		// Test saveToFile
		fromFile.saveToFile("output.txt");
		System.out.println("Polynomial saved to output.txt");
	}
}