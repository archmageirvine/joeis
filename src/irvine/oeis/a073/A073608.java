package irvine.oeis.a073;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A073608 a(1) = 1, a(n) = smallest number such that a(n) - a(n-k) is a prime power &gt; 1 for all k.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A073608 extends FiniteSequence {

  /** Construct the sequence. */
  public A073608() {
    super(1, FINITE, new Z[] {Z.ONE});
    // After six terms, both parities contain three values in a run
    // of step 2. A new term would require three powers of 2 spaced by 2.
    for (long n = 3; size() < 6; ++n) {
      int k = 1;
      while (k <= size() && n - a(k).longValueExact() > 1 && Predicates.PRIME_POWER.is(n - a(k).longValueExact())) {
        ++k;
      }
      if (k > size()) {
        add(Z.valueOf(n));
      }
    }
  }
}
