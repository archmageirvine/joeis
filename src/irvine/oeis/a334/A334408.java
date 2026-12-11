package irvine.oeis.a334;

import irvine.oeis.DivisorSetPartitions;
import irvine.oeis.FilterNumberSequence;

/**
 * A334408 Numbers k whose unitary divisors can be partitioned into two disjoint sets with equal sum, such that if d is in one set, then k/d is in the other set.
 * @author Gregory Morse
 */
public class A334408 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A334408() {
    super(1, n -> DivisorSetPartitions.reciprocalPairs(n, true));
  }
}
