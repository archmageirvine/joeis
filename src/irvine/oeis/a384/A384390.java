package irvine.oeis.a384;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A384390 Heinz numbers of integer partitions with a unique proper way to choose disjoint strict partitions of each part.
 * @author Gregory Morse
 */
public class A384390 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A384390() {
    super(false, p -> DisjointPartitionRefinements.proper(p) == 1);
  }
}
