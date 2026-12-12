package irvine.oeis.a290;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterNumberSequence;

/**
 * A290466 Unitary Zumkeller numbers: numbers k whose unitary divisors can be partitioned into two disjoint subsets whose sums are both usigma(k)/2.
 * @author Gregory Morse
 */
public class A290466 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A290466() {
    super(1, n -> DivisorBisection.exists(n, Kind.UNITARY, false));
  }
}
