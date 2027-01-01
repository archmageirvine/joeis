package irvine.oeis.a092;

import irvine.oeis.RestrictedPartTotals;

/**
 * A092268 Total number of smallest parts in all partitions of n into odd parts.
 * @author Gregory Morse
 */
public class A092268 extends RestrictedPartTotals {

  /** Construct the sequence. */
  public A092268() {
    super(1, k -> (k & 1) != 0, Mark.SMALLEST);
  }
}
