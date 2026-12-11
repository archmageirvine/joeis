package irvine.oeis.a335;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterNumberSequence;

/**
 * A335218 Exponential Zumkeller numbers: numbers whose exponential divisors can be partitioned into two disjoint subsets of equal sum.
 * @author Gregory Morse
 */
public class A335218 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A335218() {
    super(1, n -> DivisorBisection.exists(n, Kind.EXPONENTIAL, false));
  }
}
