package irvine.oeis.a334;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.PracticalDivisorProducts;

/**
 * A334898 Bi-unitary practical numbers: numbers m such that every number 1 &lt;= k &lt;= bsigma(m) is a sum of distinct bi-unitary divisors of m, where bsigma is A188999.
 * @author Gregory Morse
 */
public class A334898 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A334898() {
    super(1, 1, PracticalDivisorProducts::isBiunitary);
  }
}
