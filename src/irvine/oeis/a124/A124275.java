package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A124275 Terms of A123856 that are not terms of A124273.
 * @author Georg Fischer
 */
public class A124275 extends FilterSequence {

  /** Construct the sequence. */
  public A124275() {
    super(1, new A000040(), p -> {
      // Modulo p, the first sum is minus the number of primes congruent
      // to 1 among the first p-1 primes. The second includes the p-th prime.
      final long n = p.longValueExact();
      if (Functions.PRIME.l(n) % n != 1) {
        return false;
      }
      for (long k = 1; k < n; ++k) {
        if (Functions.PRIME.l(k) % n == 1) {
          return false;
        }
      }
      return true;
    });
  }
}
