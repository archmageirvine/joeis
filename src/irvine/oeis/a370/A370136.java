package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A370136 Triangle read by rows: T(n,k) = arithmetic derivative of ((A002110(n) + A002110(k)) / A002110(k)), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A370136 extends BaseTriangle {

  /** Construct the sequence. */
  public A370136() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final Z a = Functions.PRIMORIAL_COUNT.z(n);
    final Z b = Functions.PRIMORIAL_COUNT.z(k);
    return Functions.ARD.z(a.divide(b).add(1));
  }
}
