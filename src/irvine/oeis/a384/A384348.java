package irvine.oeis.a384;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A384348 Number of integer partitions of n with no proper way to choose disjoint strict partitions of each part.
 * @author Gregory Morse
 */
public class A384348 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A384348() {
    super(0, true, p -> DisjointPartitionRefinements.proper(p) == 0);
  }
}
