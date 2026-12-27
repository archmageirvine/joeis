package irvine.oeis.a254;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A254317 a(n) is the least number k such that the number of distinct digits in the prime factorization of k is n (counting terms of the form p^1 as p).
 * @author Georg Fischer, Gregory Morse
 */
public class A254317 extends FiniteSequence {

  private static int mask(final int n) {
    int mask = 0;
    for (int k = n; k != 0; k /= 10) {
      mask |= 1 << (k % 10);
    }
    return mask;
  }

  /** Construct the sequence. */
  public A254317() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final int[] first = new int[11];
    first[1] = 1;
    int missing = 9;
    final int[] remaining = new int[1 << 16];
    final int[] masks = new int[remaining.length];
    for (int lo = 2; missing > 0; lo += remaining.length) {
      for (int j = 0; j < remaining.length; ++j) {
        remaining[j] = lo + j;
        masks[j] = 0;
      }
      for (int p = 2; p * p < lo + remaining.length; p = (int) prime.nextPrime(p)) {
        final int digits = mask(p);
        for (int j = (p - lo % p) % p; j < remaining.length; j += p) {
          int e = 0;
          do {
            remaining[j] /= p;
            ++e;
          } while (remaining[j] % p == 0);
          masks[j] |= digits | (e == 1 ? 0 : mask(e));
        }
      }
      for (int j = 0; j < remaining.length; ++j) {
        final int k = Integer.bitCount(masks[j] | (remaining[j] == 1 ? 0 : mask(remaining[j])));
        if (first[k] == 0) {
          first[k] = lo + j;
          --missing;
        }
      }
    }
    for (int k = 1; k < first.length; ++k) {
      add(Z.valueOf(first[k]));
    }
  }
}
