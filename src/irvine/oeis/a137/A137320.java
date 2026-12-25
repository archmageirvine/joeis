package irvine.oeis.a137;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A137320 Coefficients of raising factorial polynomials, T(n,k) = [x^k] p(x, n) where p(x, n) = (m*x + n - 1)*p(x, n - 1) with p[x, 0] = 1, p[x, -1] = 0, p[x, 1] = m*x and m = 2. Triangle read by rows, for n &gt;= 0 and 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A137320 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A137320() {
    super(0, 0, n -> factorialPolynomial(n, 1));
  }
}
