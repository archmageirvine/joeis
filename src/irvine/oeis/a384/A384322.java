package irvine.oeis.a384;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A384322 Heinz numbers of strict integer partitions with more than one possible way to choose disjoint strict partitions of each part, i.e., strict partitions that can be properly refined.
 * @author Gregory Morse
 */
public class A384322 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A384322() {
    super(false, p -> distinct(p) && DisjointPartitionRefinements.count(p, 2) > 1);
  }
}
