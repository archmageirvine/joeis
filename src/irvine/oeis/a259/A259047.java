package irvine.oeis.a259;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A259047 Composite numbers which divide the concatenation of their prime factors, with multiplicity, in ascending order.
 * @author Georg Fischer
 */
public class A259047 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Long> mHits = new TreeSet<>();
  private long mLimit = 1;

  // Prefix product m, concatenation c, last prime q. With b = 10^digits(q)
  // we require m*q | c*b + q. Thus q | c and m | (c/q)*b + 1.
  private void finish(final long m, final Z c, final long lo, final long hi, final long b) {
    if (lo < m) {
      // Below m there is at most one candidate. Test divisibility by
      // the full product as q might also divide m.
      final long r = c.mod(m);
      final long q = m - (r <= Long.MAX_VALUE / b ? r * b % m : LongUtils.modMultiply(r, b, m));
      if (q >= lo && q <= hi && q < m && mPrime.isPrime(q) && c.multiply(b).add(q).mod(m * q) == 0) {
        mHits.add(m * q);
      }
    }
    if (hi >= m) {
      // For q >= m enumerate the complementary divisor h = c/q instead.
      final Z top = c.divide(Math.max(lo, m));
      for (Z h = Z.valueOf(m - LongUtils.modInverse(b, m)); h.compareTo(top) <= 0; h = h.add(m)) {
        final Z[] qr = c.divideAndRemainder(h);
        if (qr[1].isZero() && qr[0].compareTo(hi) <= 0 && mPrime.isPrime(qr[0].longValueExact())) {
          mHits.add(m * qr[0].longValueExact());
        }
      }
    }
  }

  private void search(final long product, final Z prefix, final long last, long scale) {
    final long bound = mLimit / product;
    for (long p = last; p <= bound / p; p = mPrime.nextPrime(p)) {
      // Neither 2 nor 5 can occur before the final prime: the last digit
      // would force repetition of 2 or 5, but 22 and 55 fail modulo 4 and 25.
      if (p == 5) {
        continue;
      }
      while (p >= scale) {
        scale *= 10;
      }
      final Z c = prefix.multiply(scale).add(p);
      final long m = product * p;
      final long max = mLimit / m;
      final long min = Math.max(p, mLimit / 10 / m + 1);
      for (long b = scale; ; b *= 10) {
        if (b > min) {
          finish(m, c, Math.max(min, b / 10), Math.min(max, b - 1), b);
        }
        if (b > max) {
          break;
        }
      }
      if (p <= max / p) {
        search(m, c, p, scale);
      }
    }
  }

  @Override
  public Z next() {
    while (mHits.isEmpty()) {
      mLimit = Math.multiplyExact(mLimit, 10);
      search(1, Z.ZERO, 3, 10);
    }
    return Z.valueOf(mHits.pollFirst());
  }
}
