package irvine.oeis.a077;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.a074.A074586;

/**
 * A077600 Number of real roots for the n-th Moebius polynomial, M(n,x), which satisfies M(n,-1)=mu(n) the Moebius function of n.
 * @author Gregory Morse
 */
public class A077600 extends A074586 {

  private int mN = 0;

  // Primitive negative remainder for Sturm's rule. Use positive multipliers
  // so clearing denominators does not change any signs.
  private static Z[] remainder(final Z[] a, final Z[] b) {
    final Z[] r = a.clone();
    final int m = b.length - 1;
    final Z scale = b[m].abs();
    for (int k = a.length - 1; k >= m; --k) {
      final Z c = b[m].signum() < 0 ? r[k].negate() : r[k];
      for (int j = 0; j < k; ++j) {
        r[j] = r[j].multiply(scale);
        if (j >= k - m) {
          r[j] = r[j].subtract(c.multiply(b[j - k + m]));
        }
      }
    }
    int length = m;
    while (length > 0 && r[length - 1].isZero()) {
      --length;
    }
    Z gcd = Z.ZERO;
    for (int k = 0; k < length; ++k) {
      gcd = gcd.gcd(r[k]);
    }
    for (int k = 0; k < length; ++k) {
      r[k] = r[k].negate().divide(gcd);
    }
    return Arrays.copyOf(r, length);
  }

  private static int roots(final Z[] p) {
    if (p.length <= 1) {
      return 0;
    }
    Z[] a = p;
    Z[] b = new Z[p.length - 1];
    for (int k = 0; k < b.length; ++k) {
      b[k] = p[k + 1].multiply(k + 1);
    }
    int count = 0;
    while (b.length > 0) {
      // Difference of variations at minus and plus infinity.
      if (((a.length - b.length) & 1) != 0) {
        count += a[a.length - 1].signum() * b[b.length - 1].signum();
      }
      final Z[] r = remainder(a, b);
      a = b;
      b = r;
    }
    // The last nonzero remainder is the gcd. Recover multiplicities.
    return count + roots(a);
  }

  @Override
  public Z next() {
    final Z[] p = new Z[++mN];
    for (int k = 0; k < p.length; ++k) {
      p[k] = mB.get(mN, k + 1);
    }
    return Z.valueOf(roots(p));
  }
}
