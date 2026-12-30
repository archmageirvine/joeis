package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.a004.A004001;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A176047 Triangle t(n,m) = A004001(m+1)+A004001(n-m+1)-A004001(n+1) read by rows, 0&lt;=m&lt;=n.
 * @author Gregory Morse
 */
public class A176047 extends BaseTriangle {

  private final A004001 mH = new A004001();

  @Override
  public Z triangleElement(final int n, final int k) {
    return Z.valueOf(mH.a(k + 1) + (long) mH.a(n - k + 1) - mH.a(n + 1));
  }
}
