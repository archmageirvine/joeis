package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032156 "CGK" (necklace, element, unlabeled) transform of 2,2,2,2,...
 * @author Sean A. Irvine
 */
public class A032156 extends A032153 {

  protected long colors(final int k) {
    return 2;
  }

  @Override
  protected int maxParts(final int n) {
    long remaining = n;
    int total = 0;
    for (int k = 1; k <= remaining; ++k) {
      final long take = Math.min(colors(k), remaining / k);
      remaining -= k * take;
      total += (int) take;
    }
    return total;
  }

  @Override
  protected Z partitions(final int n, final int k) {
    // Logarithmic derivative in y of the product of (1 + y x^s)^colors(s).
    Z sum = Z.ZERO;
    for (int i = 1; i <= k; ++i) {
      Z t = Z.ZERO;
      for (int s = 1; s <= n / i; ++s) {
        final Z c = count(n - i * s, k - i);
        if (!c.isZero()) {
          t = t.add(c.multiply(colors(s)));
        }
      }
      sum = (i & 1) == 1 ? sum.add(t) : sum.subtract(t);
    }
    return sum.divide(k);
  }
}
