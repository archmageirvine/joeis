package irvine.oeis.a357;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A357136 Triangle read by rows where T(n,k) is the number of integer compositions of n with alternating sum k = 0..n. Part of the full triangle A097805.
 * @author Gregory Morse
 */
public class A357136 extends BaseTriangle {

  @Override
  public Z triangleElement(final int n, final int k) {
    // Vandermonde convolution over the number of positive and negative summands.
    return n == 0 ? Z.ONE : ((n - k) & 1) == 0 ? Binomial.binomial(n - 1, (n - k) / 2) : Z.ZERO;
  }
}
