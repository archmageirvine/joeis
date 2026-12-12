package irvine.oeis.a335;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterNumberSequence;

/**
 * A335215 Bi-unitary Zumkeller numbers: numbers whose set of bi-unitary divisors can be partitioned into two disjoint sets of equal sum.
 * @author Gregory Morse
 */
public class A335215 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A335215() {
    super(1, n -> DivisorBisection.exists(n, Kind.BIUNITARY, false));
  }
}
