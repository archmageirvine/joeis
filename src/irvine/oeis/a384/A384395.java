package irvine.oeis.a384;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A384395 Number of integer partitions of n with more than one proper way to choose disjoint strict partitions of each part.
 * @author Gregory Morse
 */
public class A384395 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A384395() {
    super(0, false, p -> DisjointPartitionRefinements.proper(p) > 1);
  }
}
