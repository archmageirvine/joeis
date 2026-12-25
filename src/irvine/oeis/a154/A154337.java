package irvine.oeis.a154;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A154337 A triangular sequence of coefficients of polynomials: p(x,n)=(3*(x - 1)^(n)*Sum[(((-1)^(n)*(2*k + 1)^(n - 1)))*x^k, {k,0, Infinity}] -(x - 1)^(n + 1)*Sum[((-1)^(n + 1)*k^n)*x^k, {k, 0, Infinity}]/x)/2.
 * @author Gregory Morse
 */
public class A154337 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A154337() {
    super(0, 1, n -> combine(affine(n - 1, 2, 1), affine(n, 1, 1), 3, -1, 2));
  }
}
