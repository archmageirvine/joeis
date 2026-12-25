package irvine.oeis.a142;

import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A142724 Irregular triangle read by rows: row n gives coefficients in expansion of Product_{k=1..n} (1 + x^(2*k + 1)) for n &gt;= 0.
 * @author Gregory Morse
 */
public class A142724 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A142724() {
    super(0, 0, n -> product(1, n, k -> RING.onePlusXToTheN(2 * k + 1)));
  }
}
