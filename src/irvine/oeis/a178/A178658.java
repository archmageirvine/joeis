package irvine.oeis.a178;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A178658 Triangle T(n,k) read by rows: the coefficient [x^k] of the series (1-x)^(2n-1)*Sum_{l&gt;=0} A001263(n+3*l,3*l+1)*x^l, in row n&gt;=1 with exponents k&gt;=0.
 * @author Gregory Morse
 */
public class A178658 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A178658() {
    super(1, 1, n -> numerator(2 * n - 2, j -> narayana(n + 3 * j, 3 * j + 1)));
  }
}
