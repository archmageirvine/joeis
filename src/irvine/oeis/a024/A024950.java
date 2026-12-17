package irvine.oeis.a024;

import irvine.math.z.Z;

/**
 * A024950 a(n) = s(n+3)/4, where s is A024949.
 * @author Sean A. Irvine
 */
public class A024950 extends A024949 {

  @Override
  public Z a(final long n) {
    return super.a(n + 3).divide(4);
  }
}
