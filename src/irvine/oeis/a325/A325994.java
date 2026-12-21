package irvine.oeis.a325;

import irvine.math.q.Q;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A325994 Heinz numbers of integer partitions such that not every ordered pair of distinct parts has a different quotient.
 * @author Gregory Morse
 */
public class A325994 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325994() {
    super(false, p -> A325991.repeated(p, (a, b) -> new Q(a, b)));
  }
}
