package irvine.oeis.a024;

import irvine.math.z.Z;

/**
 * A024742 a(n) = A024741(n+3)/6.
 * @author Sean A. Irvine
 */
public class A024742 extends A024741 {

  @Override
  public Z a(final long n) {
    return super.a(n + 3).divide(6);
  }
}
