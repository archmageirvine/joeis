package irvine.oeis.a381;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A381434 Numbers appearing only once in A381431 (section-sum partition of prime indices).
 * @author Gregory Morse
 */
public class A381434 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A381434() {
    super(true, p -> DisjointPartitionRefinements.sections(p, 2) == 1);
  }
}
