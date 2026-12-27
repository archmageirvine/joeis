package irvine.oeis.a012;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A012884 Numbers such that every prefix and suffix is 1 or a prime.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A012884 extends FiniteSequence {

  private static boolean valid(final Fast prime, final long n) {
    for (long place = 10; place <= n; place *= 10) {
      final long suffix = n % place;
      if (suffix != 1 && !prime.isPrime(suffix)) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A012884() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final A012883 prefixes = new A012883();
    Z term;
    while ((term = prefixes.next()) != null) {
      if (valid(prime, term.longValueExact())) {
        add(term);
      }
    }
  }
}
