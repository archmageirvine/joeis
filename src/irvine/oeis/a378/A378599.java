package irvine.oeis.a378;

import irvine.oeis.DivisorBisection;
import irvine.oeis.FilterNumberSequence;

/**
 * A378599 Numbers whose divisors can be partitioned into two disjoint sets with the same sum in an odd number of ways.
 * @author Gregory Morse
 */
public class A378599 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A378599() {
    super(1, DivisorBisection::odd);
  }
}
