package irvine.oeis.a137;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A137312 Coefficients of generalized factorial polynomials p(x, n) = (x/a - (n-1))*p(x, n-1) with p(x, 0) = 1, p(x, 1) = x/a and a = 1/2. Triangle read by rows, for n &gt;= 0 and 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A137312 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A137312() {
    super(0, 0, n -> factorialPolynomial(n, -1));
  }
}
