package irvine.oeis.a025;

import irvine.math.z.Z;

/**
 * A025252 a(n) = (1/2)*s(n+3), where s = A025251.
 * @author Sean A. Irvine
 */
public class A025252 extends A025251 {

  @Override
  public Z a(final long n) {
    return super.a(n + 3).divide2();
  }
}
