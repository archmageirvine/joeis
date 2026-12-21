package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A383530 Number of non Wilf and non conjugate Wilf integer partitions of n.
 * @author Gregory Morse
 */
public class A383530 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A383530() {
    super(0, false, p -> !DisjointPartitionRefinements.wilf(p) && !DisjointPartitionRefinements.conjugateWilf(p));
  }
}
