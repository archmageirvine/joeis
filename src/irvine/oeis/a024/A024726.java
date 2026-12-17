package irvine.oeis.a024;

import irvine.math.z.Z;

/**
 * A024726 a(n) = s(n+3)/3, where s(n) = A024725(n).
 * @author Sean A. Irvine
 */
public class A024726 extends A024725 {

  @Override
  public Z a(final long n) {
    return super.a(n + 3).divide(3);
  }
}
