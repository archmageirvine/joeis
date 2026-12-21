package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A383506 Number of non Wilf section-sum partitions of n.
 * @author Gregory Morse
 */
public class A383506 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A383506() {
    super(0, false, p -> !DisjointPartitionRefinements.wilf(p) && DisjointPartitionRefinements.sections(p, 1) != 0);
  }
}
