package irvine.oeis.a391;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterNumberSequence;

/**
 * A391088 Exponential unitary Zumkeller numbers: numbers whose exponential unitary divisors can be partitioned into two disjoint subsets of equal sum.
 * @author Gregory Morse
 */
public class A391088 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A391088() {
    super(1, n -> DivisorBisection.exists(n, Kind.EXPONENTIAL_UNITARY, false));
  }
}
