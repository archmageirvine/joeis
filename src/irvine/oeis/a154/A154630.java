package irvine.oeis.a154;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A154630 A triangular sequence of polynomial coefficients: {a,b,c,d}={4, 5, 5, 0}; p(x,n)=(-1)^(n)*(1 - d - c x)^(n + 1)*Sum[(a*k + b)^n*(c*x + d)^k, {k, 0, Infinity}].
 * @author Gregory Morse
 */
public class A154630 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A154630() {
    super(0, 0, n -> scale(affine(n, 4, 5), (n & 1) == 0 ? 1 : -1, 5));
  }
}
