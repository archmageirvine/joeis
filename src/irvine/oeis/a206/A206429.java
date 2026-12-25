package irvine.oeis.a206;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A206429 Triangular array read by rows. T(n,k) is the number of rooted labeled trees on n nodes such that the root node has degree k. n&gt;=2, 1&lt;=k&lt;=n-1.
 * @author Gregory Morse
 */
public class A206429 extends BaseTriangle {
  /** Construct the sequence. */
  public A206429() {
    super(2, 2, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return Binomial.binomial(n - 2, k - 1).multiply(Z.valueOf(n - 1).pow(n - 1 - k)).multiply(n);
  }
}
