package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A176156 Regular triangle, T(n, k) = f(n, k) - f(n, 0) + 1, where f(n, k) = Sum_{j=0..k} (-1)^j*StirlingS2(n, n-j)*binomial(n,j) + Sum_{j=0..n-k} (-1)^j*StirlingS2(n, n-j)*binomial(n, j), read by rows.
 * @author Gregory Morse
 */
public class A176156 extends LambdaTriangle {

  /** Construct the sequence. */
  public A176156() {
    super(0, A176156::entry);
  }

  private static Z entry(final int n, final int k) {
    final int left = Math.min(k, n - k);
    final int right = n - left;
    Z result = Z.ONE;
    for (int j = 1; j <= left; ++j) {
      result = result.add(Binomial.binomial(n, j).multiply(Functions.STIRLING1.z(n, n - j).abs()));
    }
    for (int j = right + 1; j <= n; ++j) {
      result = result.subtract(Binomial.binomial(n, j).multiply(Functions.STIRLING1.z(n, n - j).abs()));
    }
    return result;
  }
}
