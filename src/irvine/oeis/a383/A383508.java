package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A383508 Number of integer partitions of n that are both Look-and-Say and section-sum partitions.
 * @author Gregory Morse
 */
public class A383508 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A383508() {
    super(0, true, p -> DisjointPartitionRefinements.lookAndSay(p) && DisjointPartitionRefinements.sections(p, 1) != 0);
  }
}
