package irvine.oeis.a331;

import irvine.oeis.base.BinaryBlockPartitions;

/**
 * A331856 a(n) is the least value obtained by partitioning the binary representation of n into consecutive blocks, and then reversing those blocks.
 * @author Gregory Morse
 */
public class A331856 extends BinaryBlockPartitions {

  /** Construct the sequence. */
  public A331856() {
    super(0, Operation.REVERSE, Statistic.LEAST);
  }
}
