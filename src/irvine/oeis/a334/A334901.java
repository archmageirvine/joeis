package irvine.oeis.a334;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.PracticalDivisorProducts;

/**
 * A334901 Infinitary practical numbers: numbers m such that every number 1 &lt;= k &lt;= isigma(m) is a sum of distinct infinitary divisors of m, where isigma is A049417.
 * @author Gregory Morse
 */
public class A334901 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A334901() {
    super(1, 1, PracticalDivisorProducts::isInfinitary);
  }
}
