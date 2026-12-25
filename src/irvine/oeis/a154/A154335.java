package irvine.oeis.a154;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A154335 A triangular sequence of coefficients of polynomials: p(x,n) = (2*(x - 1)^n * (Sum_{k&gt;=0} (((-1)^n*(2*k + 1)^(n - 1)))*x^k) - (x - 1)^(n + 1)*(Sum_{k&gt;=0} ((-1)^(n + 1)*k^n)*x^k)/x).
 * @author Gregory Morse
 */
public class A154335 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A154335() {
    super(0, 1, n -> combine(affine(n - 1, 2, 1), affine(n, 1, 1), 2, -1, 1));
  }
}
