package irvine.oeis.a178;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A178162 Digits (after the initial "0.") of Inextensible Type-2 Trott-like Constants.
 * @author Georg Fischer
 */
public class A178162 extends Sequence1 {

  private static final double ROOT = Math.sqrt(325);
  private long mLimit = 10;
  private long mLast = 0;

  // Compare (at+b)/(ct+d) with p/q, where t=(sqrt(325)+u)/v.
  private int compare(final long a, final long b, final long c, final long d, final long p, final long q, final int u, final int v) {
    final double t = (ROOT + u) / v;
    final double left = (a * t + b) * q;
    final double right = (c * t + d) * p;
    // All products and sums are nonnegative, and sqrt(325)+u > 1.
    // Allow for rounding the root, subtracting up to 17 and evaluating both sides.
    if (Math.abs(left - right) > 128 * Math.ulp(Math.max(left, right))) {
      return Double.compare(left, right);
    }
    final Z r = Z.valueOf(a).multiply(q).subtract(Z.valueOf(c).multiply(p));
    final Z s = Z.valueOf(b).multiply(q).subtract(Z.valueOf(d).multiply(p)).multiply(v).add(r.multiply(u));
    if (r.isZero() || r.signum() == s.signum()) {
      return s.signum();
    }
    return r.signum() * r.square().multiply(325).compareTo(s.square());
  }

  private boolean valid(final long m, final long scale, final long a, final long b, final long c, final long d, final int k) {
    // The free continued fraction tail has extrema x=1/(9+y), y=9/(1+x).
    // After an odd number of digits the free denominator ranges from 1+x to 9+y.
    final int lo = (k & 1) == 0 ? -17 : 1;
    final int hi = lo + 16;
    // Each numerator digit reverses the order of the endpoints.
    final boolean reverse = ((k + 1) & 2) != 0;
    return compare(a, b, c, d, m + 1, scale, reverse ? hi : lo, reverse ? 2 : 18) <= 0
      && compare(a, b, c, d, 9 * m + 1, 9 * scale, reverse ? lo : hi, reverse ? 18 : 2) >= 0;
  }

  private long search(final long m, final long scale, final long a, final long b, final long c, final long d, final int k) {
    final boolean leaf = scale == mLimit;
    if (leaf && m <= mLast) {
      return 0;
    }
    final boolean numerator = (k & 1) == 0;
    for (int i = 1; i <= 9; ++i) {
      final long x = numerator ? b : a;
      final long y = numerator ? a * i : a * i + b;
      final long z = numerator ? d : c;
      final long w = numerator ? c * i : c * i + d;
      final long child = 10 * m + i;
      if (valid(child, 10 * scale, x, y, z, w, k + 1)) {
        if (leaf) {
          return 0;
        }
        final long result = search(child, 10 * scale, x, y, z, w, k + 1);
        if (result != 0) {
          return result;
        }
      }
    }
    return leaf ? m : 0;
  }

  @Override
  public Z next() {
    while (mLimit <= Long.MAX_VALUE / 90) {
      final long result = search(0, 1, 1, 0, 0, 1, 0);
      if (result != 0) {
        mLast = result;
        return Z.valueOf(result);
      }
      mLimit *= 10;
    }
    throw new UnsupportedOperationException();
  }
}
