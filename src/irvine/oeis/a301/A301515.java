package irvine.oeis.a301;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A301515 Complete list of integers x &gt; 1 such that x^2 - x = y^q - y, where q is an odd prime and y is a prime power.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A301515 extends FiniteSequence {

  /** Construct the sequence. */
  public A301515() {
    super(1, FINITE, new int[0]);
    // Mignotte and Petho proved that there are precisely five such x.
    for (long x = 2; size() < 5; ++x) {
      if (is(x * (x - 1))) {
        add(Z.valueOf(x));
      }
    }
  }

  private static boolean is(final long t) {
    for (long y = 2; y * y * y <= t + y; ++y) {
      if (Predicates.PRIME_POWER.is(y)) {
        long power = y * y * y;
        int q = 3;
        while (power < t + y) {
          power *= y * y;
          q += 2;
        }
        if (power == t + y && Predicates.PRIME.is(q)) {
          return true;
        }
      }
    }
    return false;
  }
}
