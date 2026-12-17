package irvine.oeis.a024;

import irvine.math.z.Z;

/**
 * A024952 a(n) = s(n+3)/5, where s is A024951.
 * @author Sean A. Irvine
 */
public class A024952 extends A024951 {

  @Override
  public Z a(final long n) {
    return super.a(n + 3).divide(5);
  }
}
