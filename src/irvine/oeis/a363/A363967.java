package irvine.oeis.a363;

import irvine.oeis.DivisorSetPartitions;
import irvine.oeis.FilterNumberSequence;

/**
 * A363967 Numbers whose divisors can be partitioned into two disjoint sets whose both sums are squares.
 * @author Gregory Morse
 */
public class A363967 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A363967() {
    super(1, DivisorSetPartitions::squareSums);
  }
}
