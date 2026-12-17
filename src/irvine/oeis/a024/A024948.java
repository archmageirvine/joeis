package irvine.oeis.a024;

import irvine.math.z.Z;

/**
 * A024948 a(n) = s(n+3)/3, where s is A024947.
 * @author Sean A. Irvine
 */
public class A024948 extends A024947 {

  @Override
  public Z a(final long n) {
    return super.a(n + 3).divide(3);
  }
}
