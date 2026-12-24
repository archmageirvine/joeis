package irvine.oeis.a403;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403052 3-rank of the odd-order subgroup of the D_4-invariant part of the sandpile group of the wired 2n X 2n square grid.
 * @author Sean A. Irvine
 */
public class A403052 extends Sequence0 {

  // Polynomials are represented by coefficients in ascending order.
  // All coefficients are reduced modulo 3.

  private long[] mF = {1};
  private long[] mG = {2, 1};

  private static long[] trim(final long[] a) {
    int n = a.length;
    while (n > 1 && a[n - 1] == 0) {
      --n;
    }
    if (n == a.length) {
      return a;
    }
    return Arrays.copyOf(a, n);
  }

  private static long[] subtract(final long[] a, final long[] b) {
    final long[] c = new long[Math.max(a.length, b.length)];
    for (int k = 0; k < c.length; ++k) {
      c[k] = ((k < a.length ? a[k] : 0) - (k < b.length ? b[k] : 0) + 3) % 3;
    }
    return trim(c);
  }

  // Return x * a(x).
  private static long[] multiplyX(final long[] a) {
    final long[] c = new long[a.length + 1];
    System.arraycopy(a, 0, c, 1, a.length);
    return c;
  }

  // Polynomial remainder over GF(3).
  private static long[] remainder(final long[] a, final long[] b) {
    final long[] r = a.clone();
    int n = trim(r).length;
    while (n >= b.length && !(n == 1 && r[0] == 0)) {
      final int shift = n - b.length;
      final long lc = r[n - 1];
      // In GF(3), the inverse of 1 is 1 and of 2 is 2.
      final long q = lc * b[b.length - 1] % 3;
      for (int j = 0; j < b.length; ++j) {
        r[shift + j] = (r[shift + j] - q * b[j] % 3 + 3) % 3;
      }
      n = trim(r).length;
    }
    return trim(r);
  }

  // Degree of gcd(a,b).
  private static long gcdDegree(long[] a, long[] b) {
    while (!(b.length == 1 && b[0] == 0)) {
      final long[] r = remainder(a, b);
      a = b;
      b = r;
    }
    return a.length - 1;
  }

  // Calculate a(1-x) modulo 3.
  private static long[] substitute(final long[] a) {
    final long[] b = new long[a.length];
    // Binomial coefficients modulo 3.
    for (int k = 0; k < a.length; ++k) {
      long binom = 1;
      for (int j = 0; j <= k; ++j) {
        final long sign = (j & 1) == 0 ? 1 : 2;
        b[j] = (b[j] + a[k] * binom * sign) % 3;

        if (j < k) {
          binom = binom * (k - j) % 3;
          if ((j + 1) % 3 != 0) {
            // Division by j+1 modulo 3.
            binom = binom * ((j + 1) % 3 == 1 ? 1 : 2) % 3;
          } else {
            // This case is handled by the Lucas theorem below
            // through direct binomial computation.
            binom = Binomial.binomial(k, j + 1, 3);
          }
        }
      }
    }
    return trim(b);
  }

  @Override
  public Z next() {
    final long result = gcdDegree(mF, substitute(mF)) / 2;
    final long[] next = subtract(multiplyX(mG), mF);
    mF = mG;
    mG = next;
    return Z.valueOf(result);
  }
}
