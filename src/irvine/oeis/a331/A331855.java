package irvine.oeis.a331;

import irvine.oeis.base.BinaryBlockPartitions;

/**
 * A331855 a(n) is the number of distinct values obtained by partitioning the binary representation of n into consecutive blocks, and then reversing those blocks.
 * @author Gregory Morse
 */
public class A331855 extends BinaryBlockPartitions {

  /** Construct the sequence. */
  public A331855() {
    super(0, Operation.REVERSE, Statistic.COUNT);
  }
}
