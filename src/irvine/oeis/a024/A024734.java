package irvine.oeis.a024;

import irvine.math.z.Z;

/**
 * A024734 a(n) = A024733(n+3)/7.
 * @author Sean A. Irvine
 */
public class A024734 extends A024733 {

  @Override
  public Z a(final long n) {
    return super.a(n + 3).divide(7);
  }
}
