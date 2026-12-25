package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A373570 Triangle read by rows: Coefficients of the polynomials S1(n, x) * EP(n, x), where S1 denote the unsigned Stirling cycle polynomials A132393 and EP the Eulerian polynomials A173018.
 * @author Gregory Morse
 */
public class A373570 extends BaseTriangle {
  /** Construct the sequence. */
  public A373570() {
    super(0, 0, 0, n -> Math.max(1, 2 * n));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = Math.max(0, k - n + 1); j <= Math.min(n, k); ++j) {
      sum = sum.add(Functions.STIRLING1.z(n, j).abs().multiply(Functions.EULERIAN1.z(n, k - j)));
    }
    return sum;
  }
}
