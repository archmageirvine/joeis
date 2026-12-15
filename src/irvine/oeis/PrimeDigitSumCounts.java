package irvine.oeis;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts of primes of a fixed decimal length by digit sum, omitting multiples of three.
 * @author Gregory Morse
 */
public class PrimeDigitSumCounts extends FiniteSequence {

  private static int[] counts(final int digits) {
    if (digits < 2 || digits > 9) {
      throw new IllegalArgumentException();
    }
    final int limit = Z.TEN.pow(digits).intValueExact();
    final int[] counts = new int[6 * digits - 1];
    final Fast primes = new Fast();
    // Sieve odd candidates in blocks, starting just above the lower power of ten.
    final boolean[] composite = new boolean[1 << 18];
    for (int lo = limit / 10 + 1; lo < limit; lo += 2 * composite.length) {
      final int hi = Math.min(limit, lo + 2 * composite.length);
      Arrays.fill(composite, false);
      for (int p = 3; p * p < hi; p = (int) primes.nextPrime(p)) {
        int start = Math.max(p * p, (lo + p - 1) / p * p);
        if ((start & 1) == 0) {
          start += p;
        }
        for (int j = start; j < hi; j += 2 * p) {
          composite[(j - lo) / 2] = true;
        }
      }
      for (int k = lo; k < hi; k += 2) {
        if (!composite[(k - lo) / 2]) {
          final int s = Functions.DIGIT_SUM.i(k);
          ++counts[s - s / 3 - 2];
        }
      }
    }
    return counts;
  }

  /**
   * Construct the sequence.
   * @param digits number of digits, from 2 through 9
   */
  public PrimeDigitSumCounts(final int digits) {
    super(1, FINITE, counts(digits));
  }
}
