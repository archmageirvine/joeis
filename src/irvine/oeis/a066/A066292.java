package irvine.oeis.a066;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A066292 Numbers n such that n divides sigma_(2^k)(n), the sum of the 2^k powers of the divisors of n, for all k&gt;1.
 * @author Gregory Morse
 */
public class A066292 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Long> mTerms = new TreeSet<>();
  private long mLimit = 1;
  private long mRoot;

  private static boolean divides(final FactorSequence f, final long m, final int k) {
    long v = 1;
    for (final Z q : f.toZArray()) {
      final long x = LongUtils.modPow(q.longValue() % m, 1L << k, m);
      long s = 1;
      for (int j = 0; j < f.getExponent(q); ++j) {
        s = (LongUtils.modMultiply(s, x, m) + 1) % m;
      }
      v = LongUtils.modMultiply(v, s, m);
    }
    return v == 0;
  }

  private static int depth(final long p) {
    return Math.max(2, Long.numberOfTrailingZeros(p - 1));
  }

  private void check(final long n) {
    if (n <= mLimit / 2) {
      return;
    }
    final FactorSequence f = Jaguar.factor(n);
    int last = 2;
    for (final Z p : f.toZArray()) {
      last = Math.max(last, depth(p.longValue()));
    }
    // For odd p | n, after v2(p-1) squarings every other base x has
    // odd order mod p. Further squaring preserves the p-valuation of
    // (x^(e+1)-1)/(x-1), since both new plus factors are units.
    // For p = 2 the sum for an odd base has valuation v2(e+1).
    for (int k = 2; k <= last; ++k) {
      if (!divides(f, n, k)) {
        return;
      }
    }
    mTerms.add(n);
  }

  private void append(final long n, final FactorSequence core, final long start) {
    check(n);
    // At most one prime exceeds the square root of the search limit.
    // If it occurs, it must divide sigma_4 of the remaining cofactor.
    if (n <= mRoot) {
      for (final Z q : Jaguar.factor(Jaguar.factor(n).sigma(4)).toZArray()) {
        if (q.compareTo(Z.valueOf(mRoot)) > 0 && q.compareTo(Z.valueOf(mLimit / n)) <= 0) {
          check(n * q.longValue());
        }
      }
    }
    for (long p = start; p <= mRoot && p <= mLimit / n; p = mPrime.nextPrime(p)) {
      if (n % p != 0 && (p == 2 || divides(core, p, depth(p)))) {
        append(n * p, core, mPrime.nextPrime(p));
      }
    }
  }

  private void powerful(final long n, final long start) {
    for (long p = start; p <= mLimit / n / p; p = mPrime.nextPrime(p)) {
      long m = n * p;
      while (m <= mLimit / p) {
        m *= p;
        final FactorSequence core = Jaguar.factor(m);
        // At stable depth, a singleton contributes 1+x, a unit at
        // every odd prime divisor. Thus the powerful part must itself
        // supply all the odd prime powers required for divisibility.
        final long odd = m >>> Long.numberOfTrailingZeros(m);
        int k = 2;
        for (final Z q : core.toZArray()) {
          k = Math.max(k, depth(q.longValue()));
        }
        if (odd == 1 || divides(core, odd, k)) {
          append(m, core, 2);
        }
        powerful(m, mPrime.nextPrime(p));
      }
    }
  }

  @Override
  public Z next() {
    if (mLimit == 1) {
      mLimit = 2;
      return Z.ONE;
    }
    while (mTerms.isEmpty()) {
      mLimit = Math.multiplyExact(mLimit, 2);
      mRoot = Functions.SQRT.l(mLimit);
      powerful(1, 2);
    }
    return Z.valueOf(mTerms.pollFirst());
  }
}
