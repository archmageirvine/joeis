package irvine.oeis.a321;

import irvine.oeis.base.BinaryBlockPartitions;

/**
 * A321320 Largest power of 2 obtainable by partitioning the binary representation of n into consecutive blocks and then summing.
 * @author Gregory Morse
 */
public class A321320 extends BinaryBlockPartitions {

  /** Construct the sequence. */
  public A321320() {
    super(1, Operation.SUM, Statistic.GREATEST_POWER);
  }
}
