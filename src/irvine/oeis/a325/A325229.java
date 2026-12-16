package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325229 Heinz numbers of integer partitions such that lesser of the maximum part and the number of parts is 2.
 * @author Gregory Morse
 */
public class A325229 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325229() {
    super(false, p -> Math.min(p[0], p.length) == 2);
  }
}
