package irvine.oeis.a376;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterNumberSequence;

/**
 * A376862 Unitary Zumkeller numbers whose divisors can be partitioned into two disjoint subsets with equal sums and cardinalities.
 * @author Gregory Morse
 */
public class A376862 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A376862() {
    super(1, n -> DivisorBisection.exists(n, Kind.UNITARY, false) && DivisorBisection.exists(n, Kind.ORDINARY, true));
  }
}
