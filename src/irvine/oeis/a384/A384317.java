package irvine.oeis.a384;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A384317 Number of integer partitions of n with more than one possible way to choose disjoint strict partitions of each part.
 * @author Gregory Morse
 */
public class A384317 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A384317() {
    super(0, false, p -> DisjointPartitionRefinements.count(p, 2) > 1);
  }
}
