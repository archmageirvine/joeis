package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325197 Heinz numbers of integer partitions such that the difference between the length of the minimal triangular partition containing and the maximal triangular partition contained in the Young diagram is 2.
 * @author Gregory Morse
 */
public class A325197 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325197() {
    super(false, p -> A325196.gap(p) == 2);
  }
}
