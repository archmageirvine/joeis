package irvine.oeis.a024;

import irvine.math.z.Z;

/**
 * A024740 s(n+3)/4, where s is A024739.
 * @author Sean A. Irvine
 */
public class A024740 extends A024739 {

  @Override
  public Z a(final long n) {
    return super.a(n + 3).divide(4);
  }
}
