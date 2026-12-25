package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A167128 Triangle T(m,n) read by rows: T(m,n) = Sum_{k=1..n} StirlingS2(m, n) * StirlingS2(m, k).
 * @author Gregory Morse
 */
public class A167128 extends LambdaTriangle {

  /** Construct the sequence. */
  public A167128() {
    super(1, 1, 1, A167128::entry);
  }

  private static Z entry(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      sum = sum.add(Functions.STIRLING2.z(n, j));
    }
    return sum.multiply(Functions.STIRLING2.z(n, k));
  }
}
