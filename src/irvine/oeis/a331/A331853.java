package irvine.oeis.a331;

import irvine.oeis.base.BinaryBlockPartitions;

/**
 * A331853 a(n) is the number of distinct values obtained by partitioning the binary representation of n into consecutive blocks, and then applying the bitwise AND operator to the numbers represented by the blocks.
 * @author Gregory Morse
 */
public class A331853 extends BinaryBlockPartitions {

  /** Construct the sequence. */
  public A331853() {
    super(0, Operation.AND, Statistic.COUNT);
  }
}
