package irvine.oeis.a384;

import java.util.Arrays;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A384318 Number of strict integer partitions of n that are not maximally refined.
 * @author Gregory Morse
 */
public class A384318 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A384318() {
    super(0, false, p -> Arrays.stream(p).distinct().count() == p.length && DisjointPartitionRefinements.count(p, 2) > 1);
  }
}
