package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A383511 Number of integer partitions of n that are Look-and-Say and section-sum but not Wilf.
 * @author Gregory Morse
 */
public class A383511 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A383511() {
    super(0, false, p -> !DisjointPartitionRefinements.wilf(p) && DisjointPartitionRefinements.lookAndSay(p) && DisjointPartitionRefinements.sections(p, 1) != 0);
  }
}
