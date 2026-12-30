package irvine.oeis.a290;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A290696 Triangle read by rows, T(n, k) = [x^k](Sum_{k=0..n}(-1)^(n-k)*Stirling2(n, k)*k!* x^k)^2, for 0 &lt;= k &lt;= 2n.
 * @author Gregory Morse
 */
public class A290696 extends BaseTriangle {

  static Z coefficient(final int n, final int j) {
    final Z c = Functions.STIRLING2.z(n, j).multiply(Functions.FACTORIAL.z(j));
    return ((n - j) & 1) == 0 ? c : c.negate();
  }

  static Z squareCoefficient(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = Math.max(0, k - n); j <= Math.min(k, n); ++j) {
      sum = sum.add(coefficient(n, j).multiply(coefficient(n, k - j)));
    }
    return sum;
  }

  /** Construct the sequence. */
  public A290696() {
    super(0, 0, 0, n -> 2 * n + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return squareCoefficient(n, k);
  }
}
