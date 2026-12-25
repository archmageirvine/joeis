package irvine.oeis.a154;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A154284 A triangle sequence of polynomial coefficients: p(x,n)=(x - 1)^(3*n + 1)*Sum[(k*(k + 1)*(2*k + 1)/6)^n*x^k, {k, 0, Infinity}]/x.
 * @author Gregory Morse
 */
public class A154284 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A154284() {
    super(1, 1, n -> scale(squareSumNumerator(n), (n & 1) == 1 ? 1 : -1, 1));
  }
}
