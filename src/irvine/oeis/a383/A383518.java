package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A383518 Heinz numbers of integer partitions that are Look-and-Say and section-sum but not conjugate Wilf partitions.
 * @author Gregory Morse
 */
public class A383518 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A383518() {
    super(false, p -> !DisjointPartitionRefinements.conjugateWilf(p) && DisjointPartitionRefinements.lookAndSay(p) && DisjointPartitionRefinements.sections(p, 1) != 0);
  }
}
