package irvine.oeis.a024;

import irvine.math.z.Z;

/**
 * A024962 a(n) = s(n+3)/3, where s is A024961.
 * @author Sean A. Irvine
 */
public class A024962 extends A024961 {

  @Override
  public Z a(final long n) {
    return super.a(n + 3).divide(3);
  }
}
