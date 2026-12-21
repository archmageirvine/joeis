package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A383515 Heinz numbers of integer partitions that are both Look-and-Say and section-sum.
 * @author Gregory Morse
 */
public class A383515 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A383515() {
    super(true, p -> DisjointPartitionRefinements.lookAndSay(p) && DisjointPartitionRefinements.sections(p, 1) != 0);
  }
}
