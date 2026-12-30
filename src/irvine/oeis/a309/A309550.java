package irvine.oeis.a309;

import irvine.oeis.partition.FixedPartTotals;

/**
 * A309550 Sum of the odd parts in the partitions of n into 6 parts.
 * @author Gregory Morse
 */
public class A309550 extends FixedPartTotals {

  /** Construct the sequence. */
  public A309550() {
    super(6, k -> (k & 1) == 1 ? k : 0);
  }
}
