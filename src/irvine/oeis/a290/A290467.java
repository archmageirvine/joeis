package irvine.oeis.a290;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterNumberSequence;

/**
 * A290467 Unitary half-Zumkeller numbers: numbers k whose unitary proper divisors can be partitioned into two disjoint sets whose sums are equal.
 * @author Gregory Morse
 */
public class A290467 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A290467() {
    super(1, n -> DivisorBisection.exists(n, Kind.UNITARY_PROPER, false));
  }
}
