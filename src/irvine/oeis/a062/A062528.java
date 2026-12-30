package irvine.oeis.a062;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a060.A060854;

/**
 * A062528 Number of ways to fill an n X n matrix with numbers 1, 2, ..., n*n such that each row and each column is decreasing or increasing.
 * @author Gregory Morse
 */
public class A062528 extends A060854 {

  private int mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    // Schoenfield's run decomposition: when one direction is uniform,
    // sum the products of rectangular tableau counts over compositions.
    final Z[] ways = new Z[mN + 1];
    ways[0] = Z.ONE;
    for (int i = 1; i <= mN; ++i) {
      ways[i] = Z.ZERO;
      for (int j = 1; j <= i; ++j) {
        ways[i] = ways[i].add(ways[i - j].multiply(t(j, mN)));
      }
    }
    Z sum = ways[mN].multiply2().subtract(t(mN, mN)).multiply(4);
    // Otherwise both directions have exactly two runs.
    for (int a = 1; a < mN; ++a) {
      final int b = mN - a;
      for (int c = 1; c < mN; ++c) {
        final int d = mN - c;
        final Z diag = Binomial.binomial(a * c + b * d, a * c).multiply(t(a, c)).multiply(t(b, d));
        final Z off = Binomial.binomial(a * d + b * c, a * d).multiply(t(a, d)).multiply(t(b, c));
        sum = sum.add(diag.multiply(off).multiply2());
      }
    }
    return sum;
  }
}
