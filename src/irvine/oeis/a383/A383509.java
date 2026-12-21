package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A383509 Number of Look-and-Say partitions of n that are not section-sum partitions.
 * @author Gregory Morse
 */
public class A383509 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A383509() {
    super(0, false, p -> DisjointPartitionRefinements.lookAndSay(p) && DisjointPartitionRefinements.sections(p, 1) == 0);
  }
}
