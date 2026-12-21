package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A383510 Number of integer partitions of n that are neither Look-and-Say nor section-sum.
 * @author Gregory Morse
 */
public class A383510 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A383510() {
    super(0, false, p -> !DisjointPartitionRefinements.lookAndSay(p) && DisjointPartitionRefinements.sections(p, 1) == 0);
  }
}
