package irvine.oeis.a024;

import irvine.math.z.Z;

/**
 * A024724 A024723(n+3)/2.
 * @author Sean A. Irvine
 */
public class A024724 extends A024723 {

  @Override
  public Z a(final long n) {
    return super.a(n + 3).divide2();
  }
}
