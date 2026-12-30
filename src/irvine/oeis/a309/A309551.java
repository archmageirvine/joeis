package irvine.oeis.a309;

import irvine.oeis.partition.FixedPartTotals;

/**
 * A309551 Number of even parts in the partitions of n into 6 parts.
 * @author Gregory Morse
 */
public class A309551 extends FixedPartTotals {

  /** Construct the sequence. */
  public A309551() {
    super(6, k -> (k & 1) == 0 ? 1 : 0);
  }
}
