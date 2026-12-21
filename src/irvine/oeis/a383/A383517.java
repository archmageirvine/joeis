package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A383517 Heinz numbers of integer partitions that are neither Look-and-Say nor section-sum partitions.
 * @author Gregory Morse
 */
public class A383517 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A383517() {
    super(false, p -> !DisjointPartitionRefinements.lookAndSay(p) && DisjointPartitionRefinements.sections(p, 1) == 0);
  }
}
