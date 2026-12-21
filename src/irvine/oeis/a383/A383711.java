package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A383711 Number of integer partitions of n with no ones such that it is not possible to choose a family of pairwise disjoint strict integer partitions, one of each part.
 * @author Gregory Morse
 */
public class A383711 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A383711() {
    super(0, false, p -> p[p.length - 1] > 1 && DisjointPartitionRefinements.count(p, 1) == 0);
  }
}
