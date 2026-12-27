package irvine.oeis.a331;

import irvine.oeis.base.BinaryBlockPartitions;

/**
 * A331852 a(n) is the number of distinct values obtained by partitioning the binary representation of n into consecutive blocks, and then applying the bitwise XOR operator to the numbers represented by the blocks.
 * @author Gregory Morse
 */
public class A331852 extends BinaryBlockPartitions {

  /** Construct the sequence. */
  public A331852() {
    super(0, Operation.XOR, Statistic.COUNT);
  }
}
