package irvine.oeis.a175;

import irvine.math.z.Z;

/**
 * A175069 a(n) = product of perfect divisors of n / n.
 * @author Gregory Morse
 */
public class A175069 extends A175068 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    return super.next().divide(mN);
  }
}
