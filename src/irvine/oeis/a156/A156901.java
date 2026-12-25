package irvine.oeis.a156;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A156901 Triangle formed by coefficients of the expansion of p(x, n), where p(x,n) = (1 + 2*x - x^2)^(n + 1)*Sum_{j &gt;= 0} (j+1)^n*(-2*x + x^2)^j.
 * @author Gregory Morse
 */
public class A156901 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A156901() {
    super(0, 0, n -> substitute(affine(n, 1, 1), -2, 2));
  }
}
