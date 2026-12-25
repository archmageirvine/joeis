package irvine.oeis.a136;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A136159 A Chebyshev polynomial triangle of the first kind defined by T(n+1,x) = 3x*T(n,x) - T(n-1,x).
 * @author Gregory Morse
 */
public class A136159 extends BaseTriangle {
  /** Construct the sequence. */
  public A136159() {
    super(0, 0, 0, n -> n / 2 + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final int m = n - 2 * k;
    Z c = Binomial.binomial(n - k, k).multiply(Z.THREE.pow(m));
    if (m > 0) {
      c = c.subtract(Binomial.binomial(n - k - 1, k).multiply(Z.THREE.pow(m - 1)).multiply2());
    }
    return (k & 1) == 0 ? c : c.negate();
  }
}
