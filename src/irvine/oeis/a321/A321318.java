package irvine.oeis.a321;

import irvine.oeis.base.BinaryBlockPartitions;

/**
 * A321318 Number of distinct values obtained by partitioning the binary representation of n into consecutive blocks, and then summing the numbers represented by the blocks.
 * @author Gregory Morse
 */
public class A321318 extends BinaryBlockPartitions {

  /** Construct the sequence. */
  public A321318() {
    super(1, Operation.SUM, Statistic.COUNT);
  }
}
