package irvine.oeis.a033;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A033624 Primes and gaps for the first 20 distinct consecutive gaps.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A033624 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param offset first index
   * @param n number of gaps
   * @param order 0 for distinct, 1 for increasing, -1 for decreasing
   */
  protected A033624(final int offset, final int n, final int order) {
    super(offset, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final long[] gaps = new long[n];
    int run = 0;
    long p = 2;
    // Sieve successive blocks of odd numbers to avoid primality tests for large primes.
    final boolean[] composite = new boolean[1 << 16];
    outer:
    for (long lo = 3; ; lo += 2L * composite.length) {
      final long hi = lo + 2L * composite.length;
      Arrays.fill(composite, false);
      for (long r = 3; r * r < hi; r = prime.nextPrime(r)) {
        long start = Math.max(r * r, (lo + r - 1) / r * r);
        if ((start & 1) == 0) {
          start += r;
        }
        for (int j = (int) ((start - lo) / 2); j < composite.length; j += (int) r) {
          composite[j] = true;
        }
      }
      for (int j = 0; j < composite.length; ++j) {
        if (composite[j]) {
          continue;
        }
        final long q = lo + 2L * j;
        final long gap = q - p;
        if (order == 0) {
          for (int k = 0; k < run; ++k) {
            if (gap == gaps[k]) {
              run -= k + 1;
              System.arraycopy(gaps, k + 1, gaps, 0, run);
              break;
            }
          }
        } else if (run > 0 && Long.compare(gap, gaps[run - 1]) != order) {
          run = 0;
        }
        gaps[run++] = gap;
        p = q;
        if (run == n) {
          break outer;
        }
      }
    }
    for (final long gap : gaps) {
      p -= gap;
    }
    add(Z.valueOf(p));
    for (final long gap : gaps) {
      add(Z.valueOf(gap));
      p += gap;
      add(Z.valueOf(p));
    }
  }

  /** Construct the sequence. */
  public A033624() {
    this(0, 20, 0);
  }
}
