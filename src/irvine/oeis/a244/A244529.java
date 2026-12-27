package irvine.oeis.a244;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A244529 Prime numbers whose decimal expansion contains no repeated digits or zeros, whose digits cannot be rearranged to form another prime number.
 * @author Georg Fischer, Gregory Morse
 */
public class A244529 extends FiniteSequence {

  private final Fast mPrime = new Fast();

  private void search(final int[] primes, final int n, final int mask) {
    if (primes[mask] >= 0 && mPrime.isPrime(n)) {
      primes[mask] = primes[mask] == 0 ? n : -1;
    }
    for (int d = 1; d <= 9; ++d) {
      if ((mask & (1 << d)) == 0) {
        search(primes, n * 10 + d, mask | (1 << d));
      }
    }
  }

  /** Construct the sequence. */
  public A244529() {
    super(1, FINITE, new Z[0]);
    final int[] primes = new int[1 << 10];
    search(primes, 0, 0);
    Arrays.stream(primes).filter(p -> p > 0).sorted().forEach(p -> add(Z.valueOf(p)));
  }
}
