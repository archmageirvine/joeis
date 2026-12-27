package irvine.oeis.a286;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.PracticalDivisorProducts;

/**
 * A286652 Unitary practical numbers: numbers n such that every 1 &lt;= k &lt;= usigma(n) is a sum of distinct unitary divisors of n.
 * @author Gregory Morse
 */
public class A286652 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A286652() {
    super(1, 1, PracticalDivisorProducts::isUnitary);
  }
}
