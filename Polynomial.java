public class Polynomial {      // A class called Polynomial
	double[] coeff;            // An array of doubles, representing the coefficients of the polynomial
	
	public Polynomial() {      // A no-argument constructor
		coeff = new double[1]; // As the zero polynomial only has the trivial coefficient of 0
	}
	
	public Polynomial(double[] inputcoeff) { // A constructor that takes an array of double as an argument
		coeff = inputcoeff;                  // coeff is initialized with the values from an array of doubles called inputcoeff
	}
	
	public Polynomial add(Polynomial Poly) { // A method that takes one argument of type Polynomial and returns a Polynomial
		int maxlength = Math.max(this.coeff.length,
				Poly.coeff.length);          // An integer representing the longest length between the calling object and the argument
		double[] sumcoeff = new double[maxlength]; // A double to store the indexed [coefficient] sum of the two polynomials
		
		Polynomial sum = new Polynomial(sumcoeff); // The polynomial that will result from the addition of the two other polynomials
		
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
			
			sum.coeff[i] = a+b;              // Add the indexed [coefficient] value of the two polynomials
		}
		
		return sum;                          // return the polynomial resulting from the addition of the two other polynomials
	}
	
	public double evaluate(double x) {       // A method that takes one argument of type double and returns a double
		double result = 0.0;                 // A double representing the resultant value from the evaluation of the calling object (polynomial) with x
		
		int i;                               // For-loop variable
		for (i=0; i<this.coeff.length; i++) {// Loop through the entire length of the calling object polynomial
			result = result + this.coeff[i]  
					* Math.pow(x, i);        // Adjust the value of result, by evaluting term-by-term
		}
		
		return result;                       // return the evaluated result
	}
	
	public boolean hasRoot(double x) {       // A method that takes one argument of type double and returns true or false
		if (Math.abs(this.evaluate(x)) < 1e-20) { // check if the calling object (polynomial) evaluated at x is extremely close to 0 (and hence assumed to be 0, due to the precise nature of double arithmetic)
			return true;                     // return true if the evaluation is "essentially" zero
		}
		return false;                        // return false if the calling object (polynomial) evaluated at x is not extremly close to 0 (and hence unlikely to be a root)
	}
}