package irvine.oeis.a210;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A210472 Number A(n,k) of paths starting at {n}^k to a border position where one component equals 0 using steps that decrement one component by 1; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A210472 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A210472() {
    super(0);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (k == 0 || n == 0) {
      return k == 0 ? Z.ZERO : Z.ONE;
    }
    // Insert at most n-1 steps in each direction to count all interior paths.
    final Z[] paths = new Z[Math.multiplyExact(k, n - 1) + 1];
    paths[0] = Z.ONE;
    for (int d = 1; d <= k; ++d) {
      for (int j = d * (n - 1); j > 0; --j) {
        Z sum = Z.ZERO;
        for (int i = Math.max(0, j - (d - 1) * (n - 1)); i <= Math.min(j, n - 1); ++i) {
          sum = sum.add(Binomial.binomial(j, i).multiply(paths[j - i]));
        }
        paths[j] = sum;
      }
    }
    Z total = Z.ZERO;
    for (final Z count : paths) {
      total = total.add(count);
    }
    return total.multiply(k - 1).add(1);
  }
}
