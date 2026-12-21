package irvine.oeis.a384;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A384723 Heinz numbers of conjugates of maximally refined strict integer partitions.
 * @author Gregory Morse
 */
public class A384723 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A384723() {
    super(true, p -> distinct(dual(p)) && DisjointPartitionRefinements.count(dual(p), 2) == 1);
  }
}
