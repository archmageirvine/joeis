package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A362991 Triangle read by rows. T(n, k) = lcm{1, 2, ..., n+1} * Sum_{j=0..n-k} (-1)^(n-k-j) * j! * Stirling2(n - k, j) / (j + k + 1).
 * @author Gregory Morse
 */
public class A362991 extends LambdaTriangle {

  /** Construct the sequence. */
  public A362991() {
    super(0, A362991::entry);
  }

  private static Z entry(final int n, final int k) {
    Z lcm = Z.ONE;
    for (int j = 2; j <= n + 1; ++j) {
      lcm = lcm.lcm(Z.valueOf(j));
    }
    Z sum = Z.ZERO;
    for (int j = 0; j <= n - k; ++j) {
      final Z term = lcm.divide(j + k + 1).multiply(Functions.FACTORIAL.z(j)).multiply(Functions.STIRLING2.z(n - k, j));
      sum = sum.signedAdd(((n - k - j) & 1) == 0, term);
    }
    return sum;
  }
}
