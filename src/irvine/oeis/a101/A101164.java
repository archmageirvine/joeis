package irvine.oeis.a101;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a008.A008288;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A101164 Triangle read by rows: Delannoy numbers minus binomial coefficients.
 * @author Gregory Morse
 */
public class A101164 extends BaseTriangle {

  private final A008288 mDelannoy = new A008288();

  @Override
  public Z triangleElement(final int n, final int k) {
    return mDelannoy.get((long) k, (long) n - k).subtract(Binomial.binomial(n, k));
  }
}
