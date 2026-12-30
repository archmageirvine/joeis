package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A102225 Triangular matrix, read by rows, where row k is formed from the first differences of row (k-1) of its matrix square, with an appended '1' for the main diagonal.
 * @author Gregory Morse
 */
public class A102225 extends Triangle {

  private Z square(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = k; j <= n; ++j) {
      sum = sum.add(get(n, j).multiply(get(j, k)));
    }
    return sum;
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == n) {
      return Z.ONE;
    }
    final Z t = square(n - 1, k);
    return k == 0 ? t : t.subtract(square(n - 1, k - 1));
  }
}
