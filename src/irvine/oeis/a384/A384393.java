package irvine.oeis.a384;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A384393 Heinz numbers of integer partitions with more than one proper way to choose disjoint strict partitions of each part.
 * @author Gregory Morse
 */
public class A384393 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A384393() {
    super(false, p -> DisjointPartitionRefinements.proper(p) > 1);
  }
}
