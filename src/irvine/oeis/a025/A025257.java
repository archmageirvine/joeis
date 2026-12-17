package irvine.oeis.a025;

import irvine.math.z.Z;

/**
 * A025257 (1/3)*s(n+3), where s = A025256.
 * @author Sean A. Irvine
 */
public class A025257 extends A025256 {

  @Override
  public Z a(final long n) {
    return super.a(n + 3).divide(3);
  }
}
