package irvine.oeis.a403;

import irvine.math.z.Z;

/**
 * A403786 a(n) = phi^(n-1)(prime(n)^(n-1)), where phi = A000010 is the Euler totient function, and phi^(n-1) denotes phi applied n-1 times.
 * @author Sean A. Irvine
 */
public class A403786 extends A403785 {

  private long mN = 0;

  @Override
  public Z next() {
    return t(++mN, mN - 1);
  }
}
