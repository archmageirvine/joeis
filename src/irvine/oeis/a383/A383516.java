package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A383516 Heinz numbers of Look-and-Say partitions that are not section-sum partitions.
 * @author Gregory Morse
 */
public class A383516 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A383516() {
    super(false, p -> DisjointPartitionRefinements.lookAndSay(p) && DisjointPartitionRefinements.sections(p, 1) == 0);
  }
}
