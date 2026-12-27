package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325621 Heinz numbers of integer partitions whose reciprocal factorial sum is an integer.
 * @author Gregory Morse
 */
public class A325621 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325621() {
    super(true, p -> p.length == 1 ? p[0] == 1 : p[0] <= p.length && reciprocalFactorialSum(p).isInteger());
  }
}
