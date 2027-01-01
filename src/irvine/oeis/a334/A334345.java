package irvine.oeis.a334;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A334345 Numbers k such that k and k+1 are both binary Moran numbers (A334344).
 * @author Gregory Morse
 */
public class A334345 extends FilterNumberSequence {

  private static boolean is(final long n) {
    final int weight = Long.bitCount(n);
    return n % weight == 0 && Predicates.PRIME.is(n / weight);
  }

  /** Construct the sequence. */
  public A334345() {
    super(1, 1, n -> is(n) && is(n + 1));
  }
}
