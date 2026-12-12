package irvine.oeis.a380;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterNumberSequence;

/**
 * A380289 Unitary Double Zumkeller numbers: numbers whose set of unitary divisors can be partitioned into two disjoint sets with equal sums and equal cardinalities.
 * @author Gregory Morse
 */
public class A380289 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A380289() {
    super(1, n -> DivisorBisection.exists(n, Kind.UNITARY, true));
  }
}
