package irvine.oeis.a331;

import irvine.oeis.base.BinaryBlockPartitions;

/**
 * A331857 a(n) is the greatest value obtained by partitioning the binary representation of n into consecutive blocks, and then reversing those blocks.
 * @author Gregory Morse
 */
public class A331857 extends BinaryBlockPartitions {

  /** Construct the sequence. */
  public A331857() {
    super(0, Operation.REVERSE, Statistic.GREATEST);
  }
}
