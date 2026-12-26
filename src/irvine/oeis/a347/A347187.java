package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A347187 Triangle read by rows T(n,k), (n,k&gt;=0), with row/diagonal sums to overpartitions/partitions isomorphic to binomial coefficient sums to 2^n/F(n) (Fibonacci numbers) on Pascal's triangle.
 * @author Gregory Morse
 */
public class A347187 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int j = 1; j <= n / j; ++j) {
      final int r = n - j * j;
      final int c = k - j * (j - 1) / 2;
      final Z term = get(r, c).add(get(r, c - j));
      total = (j & 1) == 1 ? total.add(term) : total.subtract(term);
    }
    return total;
  }
}
