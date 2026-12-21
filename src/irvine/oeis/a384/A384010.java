package irvine.oeis.a384;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A384010 Heinz numbers of integer partitions such that it is possible to choose a family of disjoint strict partitions, one of each conjugate part.
 * @author Gregory Morse
 */
public class A384010 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A384010() {
    super(true, p -> DisjointPartitionRefinements.count(dual(p), 1) != 0);
  }
}
