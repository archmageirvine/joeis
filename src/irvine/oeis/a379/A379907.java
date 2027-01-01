package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A379907 Triangle read by rows: T(n, k) = Sum_{i=0..n-k} (-1)^(n - k - i) * binomial(n - k, i) * binomial(k + 2*i, i) * (k + 1) / (k + 1 + i).
 * @author Gregory Morse
 */
public class A379907 extends Triangle {

  /** Construct the sequence. */
  public A379907() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int i = 0; i <= n - k; ++i) {
      sum = Functions.BINOMIAL.z(n - k, i).multiply(Functions.BINOMIAL.z(k + 2L * i, i)).multiply(k + 1).divide(k + 1L + i).subtract(sum);
    }
    return sum;
  }
}
