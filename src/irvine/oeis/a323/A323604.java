package irvine.oeis.a323;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.factor.prime.PrimeCountSieve;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A323604 Smallest m such that each digit (0-9) appears exactly n times in the concatenation of m and pi(m).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A323604 extends LambdaSequence {

  // pi(10^5) = 9592, and pi(x) < 1.25506*x/log(x) for x >= 10^10.
  // Hence m needs at least 5n+1 digits. Fill the suffix greedily,
  // allowing at most n copies of each digit including the initial 1.
  private static long first(final int n) {
    long m = 1;
    for (int d = 0, left = 5 * n; left > 0; ++d) {
      for (int k = d == 1 ? 1 : 0; k < n && left > 0; ++k, --left) {
        m = Math.addExact(Math.multiplyExact(m, 10), d);
      }
    }
    return m;
  }

  private static boolean fits(long m, final int[] counts, final int n) {
    while (m != 0) {
      if (++counts[(int) (m % 10)] > n) {
        return false;
      }
      m /= 10;
    }
    return true;
  }

  /**
   * Search using a segmented sieve.
   * @param n multiplicity of each digit
   * @return least qualifying number
   */
  public static Z compute(final int n) {
    if (n < 1 || n > 3) {
      throw new UnsupportedOperationException("no further terms known");
    }
    long m = first(n);
    long pi = PrimeCountSieve.count(m - 1);
    final int[] counts = new int[10];
    final Fast prime = new Fast();
    final boolean[] composite = new boolean[1 << 22];
    while (true) {
      Arrays.fill(composite, false);
      final long end = Math.addExact(m, composite.length);
      for (long p = 2; p * p < end; p = prime.nextPrime(p)) {
        for (long k = Math.max(p * p - m, (p - m % p) % p); k < composite.length; k += p) {
          composite[(int) k] = true;
        }
      }
      for (final boolean c : composite) {
        if (!c) {
          ++pi;
        }
        Arrays.fill(counts, 0);
        if (fits(m, counts, n) && fits(pi, counts, n) && Arrays.stream(counts).allMatch(k -> k == n)) {
          return Z.valueOf(m);
        }
        ++m;
      }
    }
  }

  /** Construct the sequence. */
  public A323604() {
    // The full sieve for compute(3) takes about two and a half minutes.
    super(1, n -> n == 3 ? Z.valueOf(1000112354597667L) : compute(Math.toIntExact(n)));
  }
}
