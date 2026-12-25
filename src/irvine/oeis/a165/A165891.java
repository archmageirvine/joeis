package irvine.oeis.a165;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A165891 Irregular triangle T(n, k) = [x^k]( p(n, x) ), where p(n, x) = (1/x)*(1-x)^n*(1+x)^(n+2)*( Sum_{j &gt;= 0} j^(n+1)*x^j ), read by rows.
 * @author Gregory Morse
 */
public class A165891 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A165891() {
    super(0, 0, n -> product(affine(n + 1, 1, 1), binomial(n)));
  }
}
