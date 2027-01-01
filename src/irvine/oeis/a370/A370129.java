package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A370129 Triangle read by rows: T(n,k) = A003415(A002110(n)+A002110(k)), 0 &lt;= k &lt;= n; arithmetic derivatives of the sums of two primorial numbers.
 * @author Gregory Morse
 */
public class A370129 extends BaseTriangle {

  @Override
  public Z triangleElement(final int n, final int k) {
    final Z a = Functions.PRIMORIAL_COUNT.z(n);
    final Z b = Functions.PRIMORIAL_COUNT.z(k);
    // Split off the common primorial before differentiating.
    final Z c = a.divide(b).add(1);
    return b.multiply(Functions.ARD.z(c)).add(c.multiply(Functions.ARD.z(b)));
  }
}
