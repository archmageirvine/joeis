package irvine.oeis.a331;

import irvine.factor.prime.Fast;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a005.A005101;

/**
 * A331202 a(n) is the smallest abundant number that differs from the next abundant number by n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A331202 extends FiniteSequence {

  private final Fast mPrime = new Fast();

  private boolean possible(final long n, final long sigma, final long p, final long limit) {
    // Each new prime q raises the abundancy by less than q/(q-1).
    long num = sigma;
    long den = n;
    long product = n;
    for (long q = p; product <= limit / q; q = mPrime.nextPrime(q)) {
      product *= q;
      num *= q;
      den *= q - 1;
    }
    return num > 2 * den;
  }

  private boolean gapFive(final long start) {
    for (int k = 1; k < 5; ++k) {
      if (Predicates.ABUNDANT.is(start + k)) {
        return false;
      }
    }
    return true;
  }

  private long search(final long n, final long sigma, final long least, final long limit) {
    long best = Long.MAX_VALUE;
    if (sigma > 2 * n) {
      final long start = n % 6 == 1 ? n : n - 5;
      if (gapFive(start)) {
        return start;
      }
    }
    for (long p = least; p <= limit / n && possible(n, sigma, p, limit); p = mPrime.nextPrime(p)) {
      long sum = 1;
      for (long v = n; v <= limit / p; ) {
        v *= p;
        sum = p * sum + 1;
        best = Math.min(best, search(v, sigma * sum, mPrime.nextPrime(p), limit));
      }
    }
    return best;
  }

  /** Construct the sequence. */
  public A331202() {
    super(1, FINITE, new int[0]);
    // Every multiple of 6 from 12 on is abundant, so gaps cannot exceed 6.
    final A005101 seq = new A005101();
    final long[] first = new long[7];
    long prev = seq.next().longValueExact();
    int missing = 5;
    while (missing > 0) {
      final long next = seq.next().longValueExact();
      final int gap = (int) (next - prev);
      if (gap != 5 && first[gap] == 0) {
        first[gap] = prev;
        --missing;
      }
      prev = next;
    }
    // A gap of five joins a multiple of 6 to an odd abundant number coprime to 6.
    for (long limit = 64; ; limit *= 2) {
      first[5] = search(1, 1, 5, limit);
      if (first[5] <= limit - 5) {
        break;
      }
    }
    for (int k = 1; k <= 6; ++k) {
      add(Z.valueOf(first[k]));
    }
  }
}
