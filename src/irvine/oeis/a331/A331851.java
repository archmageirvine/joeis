package irvine.oeis.a331;

import irvine.oeis.base.BinaryBlockPartitions;

/**
 * A331851 a(n) is the number of distinct values obtained by partitioning the binary representation of n into consecutive blocks, and then multiplying the numbers represented by the blocks.
 * @author Gregory Morse
 */
public class A331851 extends BinaryBlockPartitions {

  /** Construct the sequence. */
  public A331851() {
    super(0, Operation.PRODUCT, Statistic.COUNT);
  }
}
