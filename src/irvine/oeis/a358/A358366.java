package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A358366 Table read by rows. T(n, k) = [x^k] n! * Sum_{j=0..n} binomial(n*x, j).
 * @author Gregory Morse
 */
public class A358366 extends LambdaTriangle {

  /** Construct the sequence. */
  public A358366() {
    super(0, (n, k) -> {
      Z sum = Z.ZERO;
      Z scale = Z.ONE;
      for (int j = n; j >= k; --j) {
        sum = sum.add(Functions.STIRLING1.z(j, k).multiply(scale));
        scale = scale.multiply(j);
      }
      return sum.multiply(Z.valueOf(n).pow(k));
    });
  }
}
