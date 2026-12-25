package irvine.oeis.a154;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A154334 A triangular sequence of coefficients of polynomials: p(x,n) = ((x - 1)^n *(Sum_{k&gt;=0} (((-1)^n*(2*k + 1)^(n - 1)))*x^k) + (x - 1)^(n + 1)*(Sum_{k&gt;=0} ((-1)^(n + 1)*k^n)*x^k)/x)/2.
 * @author Gregory Morse
 */
public class A154334 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A154334() {
    super(0, 1, n -> combine(affine(n - 1, 2, 1), affine(n, 1, 1), 1, 1, 2));
  }
}
