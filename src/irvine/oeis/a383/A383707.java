package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A383707 Heinz numbers of maximally refined strict integer partitions.
 * @author Gregory Morse
 */
public class A383707 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A383707() {
    super(true, p -> distinct(p) && DisjointPartitionRefinements.count(p, 2) == 1);
  }
}
