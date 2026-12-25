package irvine.oeis.a156;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A156918 Triangle formed by coefficients of the expansion of p(x,n) = (1+x-x^2)^(n+1)*Sum_{j &gt;= 0} (2*j+1)^n*(-x + x^2)^j.
 * @author Gregory Morse
 */
public class A156918 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A156918() {
    super(0, 0, n -> substitute(affine(n, 2, 1), -1, 2));
  }
}
