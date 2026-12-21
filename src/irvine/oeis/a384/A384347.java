package irvine.oeis.a384;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A384347 Heinz numbers of integer partitions with exactly two possible ways to choose disjoint strict partitions of each part.
 * @author Gregory Morse
 */
public class A384347 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A384347() {
    super(false, p -> DisjointPartitionRefinements.count(p, 3) == 2);
  }
}
