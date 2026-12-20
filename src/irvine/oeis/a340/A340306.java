package irvine.oeis.a340;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a065.A065642;

/**
 * A340306 Numbers k &gt; 1 such that A065642(k) = A081761(k).
 * @author Gregory Morse
 */
public class A340306 extends Sequence1 {

  private static final int BLOCK = 1 << 16;
  private final A065642 mSuccessor = new A065642();
  private final TreeSet<Long> mTerms = new TreeSet<>();
  private final Map<Long, Long> mPending = new HashMap<>();
  private long mStart = 2;

  private void sieve() {
    final long end = Math.addExact(mStart, BLOCK);
    final long[] residual = new long[BLOCK];
    final long[] radical = new long[BLOCK];
    final long[] signature = new long[BLOCK];
    Arrays.fill(radical, 1);
    Arrays.fill(signature, 1);
    for (int i = 0; i < BLOCK; ++i) {
      residual[i] = mStart + i;
    }
    // Encode the multiset of exponents by replacing each p^e with prime(e).
    final Fast primes = new Fast();
    for (long p = 2; p <= (end - 1) / p; p = primes.nextPrime(p)) {
      for (long j = (p - mStart % p) % p; j < BLOCK; j += p) {
        final int i = (int) j;
        radical[i] *= p;
        long code = 1;
        do {
          residual[i] /= p;
          code = primes.nextPrime(code);
        } while (residual[i] % p == 0);
        signature[i] *= code;
      }
    }
    // Resolve each previous block's last candidate at the first recurrence
    // of its signature. Later hits must wait until earlier candidates settle.
    final Map<Long, Integer> last = new HashMap<>();
    for (int i = 0; i < BLOCK; ++i) {
      if (residual[i] > 1) {
        radical[i] *= residual[i];
        signature[i] *= 2;
      }
      final long n = mStart + i;
      if (radical[i] != n) {
        final Integer k = last.put(signature[i], i);
        if (k == null) {
          final Long previous = mPending.remove(signature[i]);
          if (previous != null && mSuccessor.a(previous).equals(Z.valueOf(n))) {
            mTerms.add(previous);
          }
        } else if (radical[i] == radical[k] && mSuccessor.a(mStart + k).equals(Z.valueOf(n))) {
          mTerms.add(mStart + k);
        }
      }
    }
    for (final int i : last.values()) {
      final long n = mStart + i;
      final int[] exponents = FactorUtils.sortedPrimeSignature(Z.valueOf(n));
      if (exponents[0] != exponents[exponents.length - 1]
        && Arrays.equals(exponents, FactorUtils.sortedPrimeSignature(mSuccessor.a(n)))) {
        mPending.put(signature[i], n);
      }
    }
    mStart = end;
  }

  @Override
  public Z next() {
    while (mTerms.isEmpty() || mPending.values().stream().anyMatch(k -> k < mTerms.first())) {
      sieve();
    }
    return Z.valueOf(mTerms.pollFirst());
  }
}
