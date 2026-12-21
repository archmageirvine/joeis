package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325992 Heinz numbers of integer partitions such that not every ordered pair of distinct parts has a different difference.
 * @author Gregory Morse
 */
public class A325992 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325992() {
    super(false, p -> A325991.repeated(p, (a, b) -> a - b));
  }
}
