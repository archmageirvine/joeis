package irvine.oeis.a309;

import irvine.oeis.partition.FixedPartTotals;

/**
 * A309552 Sum of the even parts in the partitions of n into 6 parts.
 * @author Gregory Morse
 */
public class A309552 extends FixedPartTotals {

  /** Construct the sequence. */
  public A309552() {
    super(6, k -> (k & 1) == 0 ? k : 0);
  }
}
