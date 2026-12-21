package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A383710 Number of integer partitions of n such that it is not possible to choose a family of pairwise disjoint strict integer partitions, one of each part.
 * @author Gregory Morse
 */
public class A383710 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A383710() {
    super(0, false, p -> DisjointPartitionRefinements.count(p, 1) == 0);
  }
}
