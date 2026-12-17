package irvine.oeis.a024;

import irvine.math.z.Z;

/**
 * A024956 a(n) = A024955(n+3)/7.
 * @author Sean A. Irvine
 */
public class A024956 extends A024955 {

  @Override
  public Z a(final long n) {
    return super.a(n + 3).divide(7);
  }
}
