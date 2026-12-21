package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A176664 A leading coefficient adjusted symmetrical triangle of polynomial coefficients based on:p(x,n)=Sum[k!*Binomial[x, k], {k, 0, n}].
 * @author Gregory Morse
 */
public class A176664 extends LambdaTriangle {

  private static Z coeff(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = k; j <= n; ++j) {
      sum = sum.add(Functions.STIRLING1.z(j, k));
    }
    return sum;
  }

  /** Construct the sequence. */
  public A176664() {
    super(0, (n, k) -> coeff(n, k).add(coeff(n, n - k)).subtract(1));
  }
}
