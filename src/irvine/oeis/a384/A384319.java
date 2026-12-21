package irvine.oeis.a384;

import java.util.Arrays;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A384319 Number of strict integer partitions of n with exactly two possible ways to choose disjoint strict partitions of each part.
 * @author Gregory Morse
 */
public class A384319 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A384319() {
    super(0, false, p -> Arrays.stream(p).distinct().count() == p.length && DisjointPartitionRefinements.count(p, 3) == 2);
  }
}
