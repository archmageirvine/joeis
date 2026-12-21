package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A383519 Number of section-sum partitions of n that have all distinct multiplicities (Wilf).
 * @author Gregory Morse
 */
public class A383519 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A383519() {
    super(0, true, p -> DisjointPartitionRefinements.wilf(p) && DisjointPartitionRefinements.sections(p, 1) != 0);
  }
}
