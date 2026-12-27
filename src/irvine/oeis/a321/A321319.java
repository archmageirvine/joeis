package irvine.oeis.a321;

import irvine.oeis.base.BinaryBlockPartitions;

/**
 * A321319 Smallest power of 2 obtainable by partitioning the binary representation of n into consecutive blocks and then summing.
 * @author Gregory Morse
 */
public class A321319 extends BinaryBlockPartitions {

  /** Construct the sequence. */
  public A321319() {
    super(1, Operation.SUM, Statistic.LEAST_POWER);
  }
}
