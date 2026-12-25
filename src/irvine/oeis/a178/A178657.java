package irvine.oeis.a178;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A178657 Irregular triangle: the coefficient [x^k] of the polynomial (1-x)^(2*n-1) * Sum_{s&gt;=0} A001263(n+2*s,2*s+1)*x^s in row n &gt;= 1 and column k &gt;= 0.
 * @author Gregory Morse
 */
public class A178657 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A178657() {
    super(1, 1, n -> numerator(2 * n - 2, j -> narayana(n + 2 * j, 2 * j + 1)));
  }
}
