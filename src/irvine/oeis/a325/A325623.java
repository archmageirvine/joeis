package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325623 Heinz numbers of integer partitions whose reciprocal factorial sum is the reciprocal of an integer.
 * @author Gregory Morse
 */
public class A325623 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325623() {
    super(true, p -> p.length == 1 ? true : reciprocalFactorialSum(p).num().isOne());
  }
}
