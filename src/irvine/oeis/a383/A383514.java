package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A383514 Heinz numbers of non Wilf section-sum partitions.
 * @author Gregory Morse
 */
public class A383514 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A383514() {
    super(false, p -> !DisjointPartitionRefinements.wilf(p) && DisjointPartitionRefinements.sections(p, 1) != 0);
  }
}
