package irvine.oeis.a156;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A156890 Triangle formed by coefficients of the expansion of p(x, n), where p(x,n) = (1+x-x^2)^(n+1)*Sum_{j &gt;= 0} (j+1)^n*(-x + x^2)^j.
 * @author Gregory Morse
 */
public class A156890 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A156890() {
    super(0, 0, n -> substitute(affine(n, 1, 1), -1, 2));
  }
}
