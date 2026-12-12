package irvine.oeis.a378;

import irvine.oeis.DivisorBisection;
import irvine.oeis.FilterNumberSequence;

/**
 * A378652 Numbers whose divisors can be partitioned in exactly two ways into two disjoint sets with the same sum.
 * @author Gregory Morse
 */
public class A378652 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A378652() {
    super(1, DivisorBisection::two);
  }
}
