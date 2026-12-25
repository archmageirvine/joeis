package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A356654 Triangle read by rows. T(n, k) = k! * Sum_{j=k..n} Lah(n, j) * Stirling2(j, k), where Lah(n, k) = A271703(n, k).
 * @author Gregory Morse
 */
public class A356654 extends LambdaTriangle {

  /** Construct the sequence. */
  public A356654() {
    super(0, A356654::entry);
  }

  private static Z entry(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = Math.max(1, k); j <= n; ++j) {
      final Z lah = Binomial.binomial(n, j).multiply(Functions.FACTORIAL.z(n - 1)).divide(Functions.FACTORIAL.z(j - 1));
      sum = sum.add(lah.multiply(Functions.STIRLING2.z(j, k)));
    }
    return sum.multiply(Functions.FACTORIAL.z(k));
  }
}
