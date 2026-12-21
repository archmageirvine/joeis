package irvine.oeis.a381;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A381435 Numbers appearing more than once in A381431 (section-sum partition of prime indices).
 * @author Gregory Morse
 */
public class A381435 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A381435() {
    super(false, p -> DisjointPartitionRefinements.sections(p, 2) > 1);
  }
}
