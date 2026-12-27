package irvine.oeis.a235;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A235152 Let x(1)x(2)...x(q) the decimal expansion of the numbers k having exactly q distinct prime divisors p(1) &lt; p(2) &lt; ... &lt; p(q). Sequence lists the numbers k such that p(1)/x(1) + p(2)/x(2) + ... + p(q)/x(q) is an integer.
 * @author Georg Fischer, Gregory Morse
 */
public class A235152 extends FiniteSequence {

  private final Fast mPrime = new Fast();

  private void search(final TreeSet<Long> values, final boolean reverse, final long[] factors, final int k, final long n, final long limit) {
    if (k == factors.length) {
      if (n > limit / 10) {
        long sum = 0;
        long m = n;
        for (int j = 0; j < k; ++j, m /= 10) {
          if (m % 10 == 0) {
            return;
          }
          sum += 2520 * factors[reverse ? j : k - 1 - j] / (m % 10);
        }
        if (sum % 2520 == 0) {
          values.add(n);
        }
      }
      return;
    }
    for (long p = k == 0 ? 2 : mPrime.nextPrime(factors[k - 1]); ; p = mPrime.nextPrime(p)) {
      long bound = limit / n;
      for (int j = k; j < factors.length; ++j) {
        bound /= p;
      }
      if (bound == 0) {
        return;
      }
      factors[k] = p;
      for (long m = n; m <= limit / p; m *= p) {
        search(values, reverse, factors, k + 1, m * p, limit);
      }
    }
  }

  A235152(final boolean reverse) {
    super(1, FINITE, new Z[0]);
    final TreeSet<Long> values = new TreeSet<>();
    // The eleventh primorial already has 12 digits.
    long limit = 1;
    for (int d = 1; d <= 10; ++d) {
      limit *= 10;
      search(values, reverse, new long[d], 0, 1, limit - 1);
    }
    for (final long n : values) {
      add(Z.valueOf(n));
    }
  }

  /** Construct the sequence. */
  public A235152() {
    this(false);
  }
}
