package irvine.oeis.a158;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A158782 Irregular triangle of coefficients of p(n, x) = (1 - x^2)^(n+1)*Sum_{j &gt;= 0} (4*j+ 1)^n*x^(2*j), read by rows.
 * @author Gregory Morse
 */
public class A158782 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A158782() {
    super(0, 0, n -> substitute(affine(n, 4, 1), 0, 2));
  }
}
