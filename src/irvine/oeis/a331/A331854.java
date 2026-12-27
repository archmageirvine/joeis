package irvine.oeis.a331;

import irvine.oeis.base.BinaryBlockPartitions;

/**
 * A331854 a(n) is the number of distinct values obtained by partitioning the binary representation of n into consecutive blocks, and then applying the bitwise OR operator to the numbers represented by the blocks.
 * @author Gregory Morse
 */
public class A331854 extends BinaryBlockPartitions {

  /** Construct the sequence. */
  public A331854() {
    super(0, Operation.OR, Statistic.COUNT);
  }
}
