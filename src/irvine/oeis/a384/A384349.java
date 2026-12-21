package irvine.oeis.a384;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A384349 Heinz numbers of integer partitions with no proper way to choose disjoint strict partitions of each part.
 * @author Gregory Morse
 */
public class A384349 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A384349() {
    super(true, p -> DisjointPartitionRefinements.proper(p) == 0);
  }
}
