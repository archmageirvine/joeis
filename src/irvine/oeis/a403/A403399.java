package irvine.oeis.a403;

import irvine.math.z.Z;

/**
 * A403399 Least common multiple of the entries in the n-th row of triangle A403398.
 * @author Sean A. Irvine
 */
public class A403399 extends A403398 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z lcm = Z.ONE;
    for (long k = 0; k < mN; ++k) {
      lcm = lcm.lcm(super.next());
    }
    return lcm;
  }
}
