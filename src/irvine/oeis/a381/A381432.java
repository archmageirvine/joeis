package irvine.oeis.a381;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A381432 Heinz numbers of section-sum partitions. Union of A381431.
 * @author Gregory Morse
 */
public class A381432 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A381432() {
    super(true, p -> DisjointPartitionRefinements.sections(p, 1) != 0);
  }
}
