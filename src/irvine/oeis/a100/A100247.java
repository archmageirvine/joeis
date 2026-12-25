package irvine.oeis.a100;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A100247 Slanted Catalan convolution table, read by rows of 2*n+1 terms in row n, where T(n,k) = C(n+2*k-[k/2],k)*(n-[k/2])/(n+2*k-[k/2]).
 * @author Gregory Morse
 */
public class A100247 extends BaseTriangle {
  /** Construct the sequence. */
  public A100247() {
    super(0, 0, 0, n -> 2 * n + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final long d = n + 2L * k - k / 2;
    return d == 0 ? Z.ONE : Binomial.binomial(d, k).multiply(n - k / 2).divide(d);
  }
}
