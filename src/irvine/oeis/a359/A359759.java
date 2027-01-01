package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a354.A354794;
import irvine.oeis.triangle.Triangle;

/**
 * A359759 Table read by rows. T(n, k) = (-1)^(n - k) * Sum_{j=k..n} binomial(n, j) * A354794(j, k) * j^(n - j).
 * @author Gregory Morse
 */
public class A359759 extends Triangle {

  private final A354794 mA = new A354794();

  /** Construct the sequence. */
  public A359759() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = k; j <= n; ++j) {
      sum = sum.add(Functions.BINOMIAL.z(n, j).multiply(mA.a(j, k)).multiply(Z.valueOf(j).pow(n - j)));
    }
    return ((n - k) & 1) == 0 ? sum : sum.negate();
  }
}
