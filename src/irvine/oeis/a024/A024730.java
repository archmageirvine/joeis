package irvine.oeis.a024;

import irvine.math.z.Z;

/**
 * A024730 a(n) = s(n+3)/5, where s is A024729.
 * @author Sean A. Irvine
 */
public class A024730 extends A024729 {

  @Override
  public Z a(final long n) {
    return super.a(n + 3).divide(5);
  }
}
