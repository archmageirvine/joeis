package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;

/**
 * A188122 Table read by downward antidiagonals: T(n,k) is the number of strictly increasing arrangements of n nonzero numbers in -(n+k-2)..(n+k-2) with sum zero.
 * @author Gregory Morse
 */
public class A188122 extends SymmetricZeroSumArray {

  /** Construct the sequence. */
  public A188122() {
    super(Rule.NONZERO_DISTINCT);
  }
}
