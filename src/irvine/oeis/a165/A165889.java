package irvine.oeis.a165;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A165889 Irregular triangle T(n, k) = [x^k]( p(n, x) ), where p(n, x) = (1-x)^(2*n+4)*( Sum_{j &gt;= 0} j^(n+1)*x^j )^2/x^2, read by rows.
 * @author Gregory Morse
 */
public class A165889 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A165889() {
    super(0, 0, n -> square(affine(n + 1, 1, 1)));
  }
}
