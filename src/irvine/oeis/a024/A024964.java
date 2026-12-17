package irvine.oeis.a024;

import irvine.math.z.Z;

/**
 * A024964 a(n) = s(n+3)/2, where s is A024963.
 * @author Sean A. Irvine
 */
public class A024964 extends A024963 {

  @Override
  public Z a(final long n) {
    return super.a(n + 3).divide2();
  }
}
