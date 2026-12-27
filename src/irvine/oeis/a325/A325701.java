package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325701 Nonprime Heinz numbers of integer partitions whose reciprocal factorial sum is the reciprocal of an integer.
 * @author Gregory Morse
 */
public class A325701 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325701() {
    super(true, p -> p.length == 1 ? false : reciprocalFactorialSum(p).num().isOne());
  }
}
