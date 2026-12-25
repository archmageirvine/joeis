package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.a008.A008288;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A113139 Number triangle, equal to half of Delannoy square array A008288.
 * @author Gregory Morse
 */
public class A113139 extends BaseTriangle {

  private final A008288 mDelannoy = new A008288();

  @Override
  public Z triangleElement(final int n, final int k) {
    return mDelannoy.get((long) n, (long) n - k);
  }
}
