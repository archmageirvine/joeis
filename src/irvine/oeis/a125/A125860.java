package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.a097.A097712;
import irvine.oeis.triangle.Triangle;

/**
 * A125860 Rectangular table where column k equals row sums of matrix power A097712^k, read by antidiagonals.
 * @author Gregory Morse
 */
public class A125860 extends Triangle {

  private final A097712 mMatrix = new A097712();

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      for (int j = 0; j <= n; ++j) {
        mMatrix.next();
      }
      return Z.ONE;
    }
    // Apply the matrix once to the preceding column of row sums.
    Z sum = Z.ZERO;
    for (int j = 0; j <= n - k; ++j) {
      sum = sum.add(mMatrix.get(n - k, j).multiply(get(j + k - 1, k - 1)));
    }
    return sum;
  }
}
