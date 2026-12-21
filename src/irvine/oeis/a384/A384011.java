package irvine.oeis.a384;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A384011 Numbers k such that it is not possible to choose disjoint strict integer partitions of each conjugate prime index of k.
 * @author Gregory Morse
 */
public class A384011 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A384011() {
    super(false, p -> DisjointPartitionRefinements.count(dual(p), 1) == 0);
  }
}
