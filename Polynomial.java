import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Polynomial {      // A class called Polynomial
	double[] coeff;            // An array of doubles, representing the NON-ZERO coefficients of the terms in the polynomial
	int[] degree;              // An array of integers, representing the degrees of the terms in the polynomial
	
	public Polynomial() {      // A no-argument constructor
		coeff = new double[0]; // As an empty polynomial has no terms, and thus no (zero) coefficients
		degree = new int[0];   // As an empty polynomial has no terms, and thus no degrees
	}
	
	public Polynomial(double[] inputcoeff, int[] inputdegree) { // A constructor that takes an array of double and an array of integers as arguments
		if (inputcoeff.length != inputdegree.length) {          // Check if the inputcoeff and inputdegree arrays are not the same length 
			throw new IllegalArgumentException("Input Arguments Are Different Lengths");  // throw an illegal argument exception because the array lengths don't match
		}
		coeff = inputcoeff;                  // coeff is initialized with the values from an array of doubles called inputcoeff
		degree = inputdegree;                // degree is initialized with the values from an array of integers called inputdegree
	}
	
	public Polynomial add(Polynomial Poly) { // A method that takes one argument of type Polynomial and returns a Polynomial
		int maxlength = Math.max(this.coeff.length,
				Poly.coeff.length);          // An integer representing the longest length between the calling object and the argument
		
		int count = 0;                       // Counter to keep track of non-zero coefficient terms in our summed polynomial
		int i;                               // For-loop variable
		for (i=0; i<maxlength; i++) {        // Loop through the entire length of the longest polynomial
			double a = 0;                    // A double to store the indexed [coefficient] value of the calling object
			double b = 0;                    // A double to store the indexed [coefficient] value of the argument
			
			if (i<this.coeff.length) {       // Check if we are within the calling object polynomial
				a = this.coeff[i];           // Set a to the coefficient corresponding to the ith index of the calling object polynomial
			}                                // otherwise, a is 0 => argument polynomial is longer than calling object polynomial
			
			if (i<Poly.coeff.length) {       // Check if we are within the argument polynomial
				b = Poly.coeff[i];           // Set b to the coefficient corresponding to the ith index of the argument polynomial
			}                                // otherwise, b is 0 => argument polynomial is shorter than calling object polynomial
			
			if (a+b != 0) {                  // Check if the summed indexed [coefficient] will be non-zero
				count++;                     // Increment the non-zero coefficient counter
			}
		}
		
		double[] sumcoeff = new double[count]; // A double array of length count to store the indexed [coefficient] sum of the two polynomials
		int[] sumdegree = new int[count];      // An integer array of length count to store the indexed [degree] sum of the two polynomials
				
		int idx = 0;                         // index variable for summed polynomial
		for (i=0; i<maxlength; i++) {        // Loop through the entire length of the longest polynomial
			double a = 0;                    // A double to store the indexed [coefficient] value of the calling object
			double b = 0;                    // A double to store the indexed [coefficient] value of the argument
			int d = 0;                       // An integer to store the indexed [degree] value of the summed polynomial
			
			if (i<this.coeff.length) {       // Check if we are within the calling object polynomial
				a = this.coeff[i];           // Set a to the coefficient corresponding to the ith index of the calling object polynomial
				d = this.degree[i];          // Set d to the degree corresponding to the ith index of the calling object polynomial
			}                                // otherwise, a is 0 => argument polynomial is longer than calling object polynomial
			
			if (i<Poly.coeff.length) {       // Check if we are within the argument polynomial
				b = Poly.coeff[i];           // Set b to the coefficient corresponding to the ith index of the argument polynomial
				d = Poly.degree[i];          // Set d to the degree corresponding to the ith index of the argument object polynomial
			}                                // otherwise, b is 0 => argument polynomial is shorter than calling object polynomial
			
			if (a+b != 0) {                  // Check if the summed indexed [coefficient] will be non-zero
				sumcoeff[idx] = a+b;         // Add the indexed [coefficient] value of the two polynomials
				sumdegree[idx] = d;          // Set the degree to that of the current indexed term
				idx++;                       // increment the index of the summed polynomial
			}
		}
		
		Polynomial sum = new Polynomial(sumcoeff, sumdegree); // The polynomial that will result from the addition of the two other polynomials
		return sum;                          // return the polynomial resulting from the addition of the two other polynomials
	}
	
	public Polynomial multiply (Polynomial poly) { // A method that takes one argument of type Polynomial and returns a Poly
		int maxlength = this.coeff.length * poly.coeff.length; // An integer representing the maximum possible number of terms of a product between the calling object and the argument
		double[] tempcoeff = new double[maxlength]; // A temporary double array of length maxlength to store the indexed [coefficient] product of the two polynomials
		int[] tempdegree = new int[maxlength];      // An temporary integer array of length maxlength to store the indexed [degree] product of the two polynomials
		int count = 0;                       // Counter to keep track of non-zero coefficient terms in our product polynomial
		
		int i,j,k;                           // For-loop variables
		for (i=0; i<this.coeff.length; i++) {// Loop through the length of the calling polynomial
			for (j=0; j<poly.coeff.length; j++) { // Loop through the length of the argument polynomial
				double c = this.coeff[i] * poly.coeff[j]; // Multiply the indexed [coefficients] of the calling object and the argument
				int d = this.degree[i] + poly.degree[j];  // Add the indexed [degrees] of the calling object and the argument
			
				for (k=0; k<count; k++) {    // Loop through the length of the product polynomial (which excludes zeroed coefficients)
					if (tempdegree[k] == d) {// Check if the indexed [degree] product of the two polynomials is equal to the sum of our input indexed [degrees] (i.e. it already exists in our product polynomial)
						tempcoeff[k] = tempcoeff[k] + c; // Add the indexed [coefficient] for an existing degree term
						break;               // stop looping if we have found an existing degree
					}
				}
				
				if (k == count && c != 0) {  // i.e. the degree does not already exist in our product polynomial AND we have a non-zero coefficient product
					tempcoeff[count] = c;    // Store the new coefficient in our product polynomial
					tempdegree[count] = d;   // Store the new degree in our product polynomial
					count++;                 // Increment the non-zero coefficient counter
				}
			}
		}
		
		double[] prodcoeff = new double[count]; // A double array of length count to store the indexed [coefficient] product of the two polynomials
		int[] proddegree = new int[count];   // An integer array of length count to store the indexed [degree] product of the two polynomials
		
		for (i=0; i<count; i++) {            // Loop through the length of the product polynomial
			prodcoeff[i] = tempcoeff[i];     // Copy the coeffficients
			proddegree[i] = tempdegree[i];   // Copy the degrees
		}
		
		Polynomial product = new Polynomial(prodcoeff, proddegree); // The polynomial that will result from the product of the two other polynomials
		return product;                      // return the polynomial resulting from the product of the two other polynomials
	}
	
	public double evaluate(double x) {       // A method that takes one argument of type double and returns a double
		double result = 0.0;                 // A double representing the resultant value from the evaluation of the calling object (polynomial) with x
		
		int i;                               // For-loop variable
		for (i=0; i<this.coeff.length; i++) {// Loop through the entire length of the calling object polynomial
			result = result + this.coeff[i]  
					* Math.pow(x, degree[i]);// Adjust the value of result, by evaluting term-by-term
		}
		
		return result;                       // return the evaluated result
	}
	
	public boolean hasRoot(double x) {       // A method that takes one argument of type double and returns true or false
		if (Math.abs(this.evaluate(x)) < 1e-20) { // check if the calling object (polynomial) evaluated at x is extremely close to 0 (and hence assumed to be 0, due to the precise nature of double arithmetic)
			return true;                     // return true if the evaluation is "essentially" zero
		}
		return false;                        // return false if the calling object (polynomial) evaluated at x is not extremly close to 0 (and hence unlikely to be a root)
	}
	
	public Polynomial (File file) throws FileNotFoundException { // A constructor that takes one argument of type File, and throws an exception when we try to access a non-existent file
		Scanner Scanny = new Scanner(file);  // A scanner called Scanny, to read from the file
		String line = Scanny.nextLine();     // Read the first line of the file, which describes the polynomial
		Scanny.close();                      // Close the scanner after reading the first line of the file
		
		String[] terms = line.split("(?=[+-])");         // A string that consists of the first line split into terms, keeping the signs
		double[] tempcoeff = new double[terms.length]; // A temporary double array of length of terms to store the coefficients
		int[] tempdegree = new int[terms.length];      // A temporary integer array of length of terms to store the degrees
		int count = 0;                       // Counter to keep track of non-zero coefficient terms in our product polynomial
		
		int i;                               // For-loop variable
		for (i=0; i<terms.length; i++) {     // Loop through the length of terms
			String term = terms[i];          // Get the current term
			double c = 0;                    // A double to store the indexed coefficient
			int d = 0;                       // An integer to store the indexed degree
			
			if (term.contains("x")) {       // Check if the term has 'x'
				String[] parts = term.split("x");       // A string that consists of the term split by each 'x'
				if (parts[0].equals("+") || parts[0].equals("")) { // Check if the coefficient is 1 (i.e. '+x' or 'x')
					c = 1;                   // Set c to 1 if the coefficient is 1
				} else if (parts[0].equals("-")) {      // Check if the coefficient is -1 (i.e. '-x')
					c = -1;                  // Set c to -1 if the coefficient is -1
				} else {                     // i.e. the coefficient is not 1 or -1
					c = Double.parseDouble(parts[0]);   // If the coefficient is not 1 or -1, figure out what it is
				}
				
				d = Integer.parseInt(parts[1]);         // Figure out what the degree is, and set d to it
			} else {                         // i.e. the term has no 'x' 
				c = Double.parseDouble(term);// Set c to be the term itself, as a 'non-x' term must be a coefficient
				d = 0;                       // As a 'non-x' term must be a coefficient, and coefficients have a degree of 0
			}
			
			if (c != 0) {                    // Check if the coefficient is non-zero
				tempcoeff[count] = c;        // Store the coefficient
				tempdegree[count] = d;       // Store the degree
				count++;                     // Increment the non-zero coefficient counter
			}
		}
		
		coeff = new double[count];           // Create a double array of coefficients of the exact size we need
		degree = new int[count];             // Create an integer array of degrees of the exact size we need
		
		for (i=0; i<count; i++) {            // Loop through the length of the polynomial (which excludes zeroed coefficients)
			coeff[i] = tempcoeff[i];         // Copy the values from the temporary coefficient array
			degree[i] = tempdegree[i];       // Copy the values from the temporary degree array
		}
	}
		
	public void saveToFile(String filename) throws IOException { // A method that takes one argument of type String that returns nothing, and throws an exception when there is an issue with file creation, writing, etc.
		BufferedWriter writey = new BufferedWriter(new FileWriter(filename)); // open the file for writing
			
		int i;                            // For-loop variable
		for (i=0; i<coeff.length; i++) {  // Loop through all the terms within the polynomial
			if (i > 0 && coeff[i] > 0) {  // Check if the term after the first term is positive
				writey.write("+");        // These positive non-atarting terms should have a '+' before them
			}
			
			if (degree[i] == 0) {                       // Check if the term has a degree of 0
				writey.write(Double.toString(coeff[i])); // Write the coefficient, as terms of degree 0 are coefficients
			} else if (coeff[i] == 1) {                  // Check if the term has a coefficient of 1
				writey.write("x" + degree[i]);           // Write the 'x' with its degree and don't include the '1' coefficient
			} else if (coeff[i] == -1) {                 // Check if the term has a coefficient of -1
				writey.write("-x" + degree[i]);          // Write the '-x' with its degree and don't include the '1' coefficient
			} else {                                     // i.e. the term does not have a zero-degree or one-coefficient
				writey.write(Double.toString(coeff[i]) + "x" + degree[i]); // Write out the term with its coefficient, 'x', and its degree
			}
		}
		
		writey.newLine();                // Write a newline at the end of the file
		writey.close();                  // Close the file
	}
}