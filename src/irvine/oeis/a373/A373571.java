package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A373571 Triangle read by rows: Coefficients of the polynomials S2(n, x) * EP(n, x), where S2 denote the Stirling set polynomials and EP the Eulerian polynomials A173018.
 * @author Gregory Morse
 */
public class A373571 extends BaseTriangle {
  /** Construct the sequence. */
  public A373571() {
    super(0, 0, 0, n -> Math.max(1, 2 * n));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = Math.max(0, k - n + 1); j <= Math.min(n, k); ++j) {
      sum = sum.add(Functions.STIRLING2.z(n, j).multiply(Functions.EULERIAN1.z(n, k - j)));
    }
    return sum;
  }
}
