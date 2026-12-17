package irvine.oeis.a385;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A385711 Primes whose digits are all distinct and pairwise coprime.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A385711 extends FiniteSequence {

  private void search(final Fast primes, final int left, final int used, final int product, final int prefix) {
    if (left == 0) {
      if (primes.isPrime(prefix)) {
        add(Z.valueOf(prefix));
      }
      return;
    }
    for (int d = 1; d <= 9; ++d) {
      if ((used & (1 << d)) == 0 && Functions.GCD.i(product, d) == 1) {
        search(primes, left - 1, used | (1 << d), product * d, 10 * prefix + d);
      }
    }
  }

  /** Construct the sequence. */
  public A385711() {
    super(1, FINITE, new Z[0]);
    final Fast primes = new Fast();
    // Besides 1, each digit consumes at least one of the primes 2, 3, 5, 7.
    for (int n = 1; n <= 5; ++n) {
      search(primes, n, 0, 1, 0);
    }
  }
}
